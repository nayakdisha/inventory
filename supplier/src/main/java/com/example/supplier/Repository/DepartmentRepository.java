package com.example.supplier.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.supplier.Entity.Department;
@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {

}
