package com.example.expense_management.controller;

import com.example.expense_management.dto.LoginDto;
import com.example.expense_management.dto.LoginResponseDto;
import com.example.expense_management.dto.RegisterDto;
import com.example.expense_management.entity.User;
import com.example.expense_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;

    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto loginDto){
      User user = userRepository.findByUsername(loginDto.getUsername()).orElseThrow(() -> new RuntimeException("Username not found"));
      if(!user.getPassword().equals(loginDto.getPassword())){
          throw new RuntimeException("Wrong password");
      }
      LoginResponseDto loginResponse = new LoginResponseDto();
      loginResponse.setUsername(user.getUsername());
      loginResponse.setId(user.getId());
      return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDto registerDto) {
        if (userRepository.findByUsername(registerDto.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username already exists");
        }
        User savedUser = new User();
        savedUser.setUsername(registerDto.getUsername());
        savedUser.setPassword(registerDto.getPassword());
        savedUser.setEmail(registerDto.getEmail());

        userRepository.save(savedUser);
        return ResponseEntity.ok("User registered successfully");
    }


    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("user not found"));
    }
}
