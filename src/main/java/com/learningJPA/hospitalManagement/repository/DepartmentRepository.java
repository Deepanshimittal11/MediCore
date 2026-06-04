package com.learningJPA.hospitalManagement.repository;

import com.learningJPA.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}