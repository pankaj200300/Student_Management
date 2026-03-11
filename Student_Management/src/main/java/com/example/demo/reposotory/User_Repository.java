package com.example.demo.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.User;

public interface User_Repository extends JpaRepository<User, Long>
{

}

