package main.controller;

import main.dto.UserDTO;
import main.model.Role;
import main.model.User;
import main.service.RoleService;
import main.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private RestTemplate restTemplate;


    public UserDTO getUserDTOFromUser(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setPassword(user.getPassword());
        userDTO.setRoleName(user.getRole().getDescription());
        return userDTO;
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable("id") Long id) {
        User user = userService.getUserById(id);
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setPassword(user.getPassword());
        userDTO.setRoleName(user.getRole().getDescription());
        return ResponseEntity.status(HttpStatus.OK).body(userDTO);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable("username") String username) {
        User user = userService.getByUsername(username);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @PostMapping("/getallusers")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserDTO> userDTOS = users.stream()
                .map(this::getUserDTOFromUser)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(userDTOS);
    }

    @PostMapping("/deleteUser")
    public ResponseEntity<?> deleteUser(@RequestBody UserDTO userDTO) {
        System.out.println("Delete User");
        try {
            userService.deleteUser(userDTO.getId());

            return getAllUsers();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ResponseEntity<>("An error occurred while deleting the user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<UserDTO> insertUser(@RequestBody UserDTO userDTO) {
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setRole(roleService.getByDescription(userDTO.getRoleName()));
        User savedUser = userService.insertUser(user);
        UserDTO savedUserDTO = getUserDTOFromUser(savedUser);
        return ResponseEntity.status(HttpStatus.OK).body(savedUserDTO);
    }

    @PostMapping("/update")
    public ResponseEntity<UserDTO> updateUser(@RequestBody UserDTO userDTO) {
        User user = new User();
        user.setId(userDTO.getId());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setRole(roleService.getByDescription(userDTO.getRoleName()));
        User savedUser = userService.updateUser(user);
        UserDTO savedUserDTO = getUserDTOFromUser(savedUser);
        return ResponseEntity.status(HttpStatus.OK).body(savedUserDTO);
    }
    @PostMapping("/getId")
    public ResponseEntity<?> getUserIdByUsername(@RequestBody UserDTO userDTO) {
        Long id = userService.getUserIdByUsername(userDTO.getUsername());
        return ResponseEntity.status(HttpStatus.OK).body(id);
    }

    @PostMapping("insertRole")
    public ResponseEntity<?> insertRole(@RequestBody Role role){
        roleService.insertRole(role);
        return ResponseEntity.status(HttpStatus.OK).body(role);
    }
}
