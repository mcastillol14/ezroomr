package ezroomr.ezroomr.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ezroomr.ezroomr.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    // Llamadas a la bdd para buscar informacion
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}
