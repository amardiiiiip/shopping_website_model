package shopease.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import shopease.entity.User;
import shopease.repository.UserRepository;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public String register(@RequestBody User user){

        User existingUser = userRepository.findByEmail(user.getEmail());

        if(existingUser != null){
            return "Email already exists";
        }

        userRepository.save(user);

        return "Registration Successful";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){

        User existingUser = userRepository.findByEmail(user.getEmail());

        if(existingUser == null){
            return "User not found";
        }

        if(existingUser.getPassword().equals(user.getPassword())){
            return "Login Successful";
        }

        return "Invalid Password";
    }
}