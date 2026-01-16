package main.repository;

import main.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);

    @Query("SELECT u FROM User u WHERE u.role.id = :roleId")
    List<User> getUsersByRole(Long roleId);

    @Query("SELECT u.id FROM User u WHERE u.username = :username")
    Long getUserIdByUsername(String username);
}
