package com.app.controller;

import com.app.dto.UserRegistrationDto;
import com.app.model.User;
import com.app.service.UserServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    private UserServiceImpl userService;

    public RegisterController(UserServiceImpl userService) {
        this.userService = userService;
    }

    @GetMapping("/registration")
    public String registerForm(Model model)
      {
        model.addAttribute("registerUser", new UserRegistrationDto());
        return "registration";
      }

    @PostMapping("/register")
    public String saveUser(@ModelAttribute("registerUser") UserRegistrationDto userRegistrationDto,Model model)
        {
            userService.save(userRegistrationDto);

            model.addAttribute("message" ,"Registered Successfully");

            return "login";
        }
}
