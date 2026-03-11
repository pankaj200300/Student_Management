package com.example.demo.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Course;

public interface course_repository extends JpaRepository<Course, Long>
{

}
