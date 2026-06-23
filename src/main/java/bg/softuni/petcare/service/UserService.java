package bg.softuni.petcare.service;

import bg.softuni.petcare.model.binding.UserLoginBindingModel;
import bg.softuni.petcare.model.binding.UserRegisterBindingModel;

public interface UserService {

    boolean register(UserRegisterBindingModel userRegisterBindingModel);

    boolean login(UserLoginBindingModel userLoginBindingModel);

    void logout();
}