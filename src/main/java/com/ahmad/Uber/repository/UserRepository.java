package com.ahmad.Uber.repository;

import com.ahmad.Uber.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface UserRepository extends     MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
}