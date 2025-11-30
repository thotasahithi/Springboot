package com.practise.taskmanagerproject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practise.taskmanagerproject.entity.Users;

public interface UserRepository extends JpaRepository<Users, Long> {

	Optional<Users> findByEmail(String email);

}
