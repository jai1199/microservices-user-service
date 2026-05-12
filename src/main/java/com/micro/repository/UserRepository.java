package com.micro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.micro.user.User;

public interface UserRepository extends JpaRepository<User, String>
{

}
