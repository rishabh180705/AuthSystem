package com.AuthSystem.secureStream.repository;

import com.AuthSystem.secureStream.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.nio.channels.FileChannel;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {


    Optional<User>  findByEmailIgnoreCase(String email);

    Optional<User>  findById(String id);
}