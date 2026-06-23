package bg.softuni.petcare.service.impl;

import bg.softuni.petcare.model.binding.UserLoginBindingModel;
import bg.softuni.petcare.model.binding.UserRegisterBindingModel;
import bg.softuni.petcare.model.entity.User;
import bg.softuni.petcare.repository.UserRepository;
import bg.softuni.petcare.service.UserService;
import bg.softuni.petcare.user.CurrentUser;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUser currentUser;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           CurrentUser currentUser) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.currentUser = currentUser;
    }

    @Override
    public boolean register(UserRegisterBindingModel userRegisterBindingModel) {

        if (!userRegisterBindingModel.getPassword()
                .equals(userRegisterBindingModel.getConfirmPassword())) {
            return false;
        }

        if (userRepository.findByUsername(
                userRegisterBindingModel.getUsername()).isPresent()) {
            return false;
        }

        if (userRepository.findByEmail(
                userRegisterBindingModel.getEmail()).isPresent()) {
            return false;
        }

        User user = new User();

        user.setUsername(userRegisterBindingModel.getUsername());
        user.setEmail(userRegisterBindingModel.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        userRegisterBindingModel.getPassword()));

        userRepository.save(user);

        return true;
    }

    @Override
    public boolean login(UserLoginBindingModel userLoginBindingModel) {

        User user = userRepository
                .findByUsername(userLoginBindingModel.getUsername())
                .orElse(null);

        if (user == null) {
            return false;
        }

        boolean passwordsMatch =
                passwordEncoder.matches(
                        userLoginBindingModel.getPassword(),
                        user.getPassword());

        if (!passwordsMatch) {
            return false;
        }

        currentUser.setId(user.getId());
        currentUser.setUsername(user.getUsername());
        currentUser.setRole(user.getRole());

        return true;
    }

    @Override
    public void logout() {
        currentUser.clear();
    }
}