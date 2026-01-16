package main.service;

import main.model.Role;

import java.util.List;

public interface RoleService {
    public Role getById(Long id);
    public Role getByDescription(String description);
    public Role insertRole(Role role);
    public List<Role> getAllRoles();
    public Role updateRole(Role role);
    public void deleteRoleById(Long id);
}
