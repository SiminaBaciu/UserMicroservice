package main.service;

import main.exception.RoleNotFoundException;
import main.model.Role;
import main.model.User;
import main.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UserService userService;


    public Role getById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFoundException("Role not found with id: " + id));
    }

    @Override
    public Role getByDescription(String description) {
        return roleRepository.findByDescription(description);
    }

    public Role insertRole(Role role) {
        return roleRepository.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Role updateRole(Role role) {
        if (!roleRepository.existsById(role.getId())) {
            throw new RoleNotFoundException("Role not found with id" + role.getId());
        }
        return roleRepository.save(role);
    }

    public void deleteRoleById(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new RoleNotFoundException("Role not found with id: " + id);
        }
        List<User> users = userService.getUsersByRole(id);
        if (users != null && !users.isEmpty()) {
            for(int i = 0; i < users.size(); i++){
                User user = users.get(i);
                userService.deleteUser(user.getId());
            }
        }
        roleRepository.deleteById(id);
    }
}
