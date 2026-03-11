package com.example.demo.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Enrollment;

public interface enrollement_repository extends JpaRepository<Enrollment, Long>
{

}
