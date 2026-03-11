package com.example.demo.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Batch;

public interface batch_repository extends JpaRepository<Batch, Long>
{

}
