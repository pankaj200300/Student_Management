package com.example.demo.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Trainer;

public interface trainer_repository extends JpaRepository<Trainer, Long>
{

}
