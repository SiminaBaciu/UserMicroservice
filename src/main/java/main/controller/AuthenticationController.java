package main.controller;

import main.config.JwtGenerator;
import main.dto.LoginDTO;
import main.model.User;
import main.service.RoleService;
import main.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/auth")
public class AuthenticationController {

    private AuthenticationManager authenticationManager;
    private PasswordEncoder passwordEncoder;
    private JwtGenerator jwtGenerator;

    @Autowired
    public UserService userService;
    @Autowired
    public RoleService roleService;


    @Autowired
    public AuthenticationController(AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, JwtGenerator jwtGenerator) {
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtGenerator = jwtGenerator;
    }

    @PostMapping("/login")
    private ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDTO.getUsername(),
                            loginDTO.getPassword()));
            System.out.println(loginDTO.getUsername() + " " + loginDTO.getPassword());
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String token = jwtGenerator.generateToken(authentication);
            System.out.println("Login success! Token: " + token);
            Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
            Map<String, Object> responseMap = new HashMap<>();
            User user = userService.getByUsername(loginDTO.getUsername());
            responseMap.put("id", user.getId());
            responseMap.put("token", token);
            responseMap.put("roles", authorities);
            System.out.println(responseMap);

            return ResponseEntity.ok().body(responseMap);

        } catch (AuthenticationException e) {
            System.out.println("Cannot log in! " + e.getMessage());
            Map<String, String> errorMap = new HashMap<>();
            errorMap.put("error", "Login failed");
            errorMap.put("message", e.getMessage());

            return ResponseEntity.badRequest().body(errorMap);
        }
    }

}
