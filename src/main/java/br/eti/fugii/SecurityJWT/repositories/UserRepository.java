package br.eti.fugii.SecurityJWT.repositories;

import br.eti.fugii.SecurityJWT.entities.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

 Optional<User> findByEmail(String email);
}
 
    
    
    

