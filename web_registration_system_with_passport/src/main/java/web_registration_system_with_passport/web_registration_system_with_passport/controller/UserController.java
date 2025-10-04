package web_registration_system_with_passport.web_registration_system_with_passport.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import web_registration_system_with_passport.web_registration_system_with_passport.dto.UserDto;
import web_registration_system_with_passport.web_registration_system_with_passport.service.UserService;

@Controller
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    //http://localhost:8080/user/new
    // Show the user registration form
    @GetMapping("/user/new")
    public String showUserForm(Model model) {
        model.addAttribute("user", new UserDto());
        return "create_user"; // name of your Thymeleaf HTML template
    }

    // Handle form submission
    @PostMapping("/users")
    public String saveUser(@Valid @ModelAttribute("user") UserDto user,
                           BindingResult result,
                           RedirectAttributes redirectAttributes,
                           Model model) {
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            return "create_user";
        }

        userService.createUser(user);
        redirectAttributes.addFlashAttribute("message", "User registered successfully!");
        return "redirect:/user/new";
    }
}
