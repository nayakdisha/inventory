package com.example.supplier.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.supplier.Dto.InfoDepartment;
import com.example.supplier.Dto.VoDepartment;
import com.example.supplier.Entity.Department;
import com.example.supplier.Repository.DepartmentRepository;
import com.example.supplier.Service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService{

    @Autowired
    private DepartmentRepository departmentRepository;

	@Override
	public List<VoDepartment> getAllDepartments() {
		// TODO Auto-generated method stub
		List<Department>departments=departmentRepository.findAll();
		List<VoDepartment>voDepartmentList=new ArrayList<VoDepartment>();
		for(Department department:departments) {
			voDepartmentList.add(convertEntToVo(department));
			
			
		}
		return voDepartmentList;
	}

	private VoDepartment convertEntToVo(Department save) {
	    VoDepartment vo = new VoDepartment();
	    
	    // Yahan sahi syntax use karein
	    vo.setD_id(save.getD_id());
	    vo.setName(save.getName());
	    vo.setCreatedBy(save.getCreatedBy());
	    vo.setCreatedDate(save.getCreatedDate());
	    vo.setLastModifyBy(save.getLastModifyBy());
	    vo.setLastModifyDate(save.getLastModifyDate());
	    
	    return vo; // Null ki jagah object return karein
	}

	@Override
	public VoDepartment saveDepartment(InfoDepartment info) {
		// TODO Auto-generated method stub
		Department departmentObj=convertInfoToEnt(info);
		Department save=departmentRepository.save(departmentObj);
		return convertEntToVo(save);
	}

	private Department convertInfoToEnt(InfoDepartment info) {
		// TODO Auto-generated method stub
		Department ent=new Department();
		if(info.getD_id()!=null) {
			ent.setD_id(info.getD_id());
		}
		ent.setCreatedBy(info.getCreatedBy());
		ent.setCreatedDate(info.getCreatedDate());
		ent.setLastModifyBy(info.getLastModifyBy());
		ent.setCreatedDate(info.getCreatedDate());
		ent.setName(info.getName());
		
		return ent;
	}

	@Override
	public Department updateDepartment(InfoDepartment info) {
		// TODO Auto-generated method stub
	    if (info.getD_id() == null) {
            throw new IllegalArgumentException("Department ID must not be null for update operation.");
        }
	    Optional<Department>existingDepartmentOpt=departmentRepository.findById(info.getD_id());
		if(existingDepartmentOpt.isPresent()) {
			Department departmentToUpdate=existingDepartmentOpt.get();
			
			departmentToUpdate.setD_id(info.getD_id());
			departmentToUpdate.setName(info.getName());
			departmentToUpdate.setCreatedBy(info.getCreatedBy());
			departmentToUpdate.setCreatedDate(info.getCreatedDate());
			departmentToUpdate.setLastModifyBy(info.getLastModifyBy());
			departmentToUpdate.setLastModifyDate(info.getLastModifyDate());
		
		return departmentRepository.save(departmentToUpdate);
	}

		else {
			Department newDepartment=convertInfoToEnt(info);
			return departmentRepository.save(newDepartment);
			
		}	
	}
	@Override
	public void deletedById(Long d_id) {
		// TODO Auto-generated method stub
		departmentRepository.deleteById(d_id);
	}

	@Override
	public Department getDepartmentById(Long d_id) {
		// TODO Auto-generated method stub
		return departmentRepository.findById(d_id).orElse(null);
	}

}
