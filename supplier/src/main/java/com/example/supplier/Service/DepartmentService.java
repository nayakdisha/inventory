package com.example.supplier.Service;

import java.util.List;

import com.example.supplier.Dto.InfoDepartment;
import com.example.supplier.Dto.VoDepartment;
import com.example.supplier.Entity.Department;

public interface DepartmentService {
List<VoDepartment>getAllDepartments();
VoDepartment saveDepartment(InfoDepartment info);
Department updateDepartment(InfoDepartment info);
void deletedById(Long d_id);
Department getDepartmentById(Long d_id);
}
