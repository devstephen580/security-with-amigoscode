package com.devstephen.security_with_amigoscode.repository;

import com.devstephen.security_with_amigoscode.user.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {

  Optional<User> findByEmail(String email);

  boolean existsByEmail(String email);
}
