package com.example.supplier.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.supplier.Dto.InfoSupplier;
import com.example.supplier.Dto.VoSupplier;
import com.example.supplier.Entity.Supplier;
import com.example.supplier.Repository.SupplierRepository;
import com.example.supplier.Service.SupplierService;

@Service
public class SupplierServiceimpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public List<VoSupplier> getAllSuppliers() {
        List<Supplier> suppliers = supplierRepository.findAll();
        List<VoSupplier> voSupplierList = new ArrayList<VoSupplier>();
        for (Supplier supplier : suppliers) {
            voSupplierList.add(convertEntoToVo(supplier));
        }
        return voSupplierList;
    }

    @Override
    public VoSupplier saveSupplier(InfoSupplier info) {
        Long id = (info.getS_id() == null) ? 0L : info.getS_id();

        // Yahan count check karein
        if (supplierRepository.countByEmailAndSIdNot(info.getEmail(), id) > 0) {
            throw new RuntimeException("Supplier with this email already exists!");
        }
     // 2. CreatedBy set karein
   
        Supplier supplierObj = convertInfoToEnt(info);
        Supplier save = supplierRepository.save(supplierObj);
        return convertEntoToVo(save);
    }
    @Override
    public Supplier updateSupplier(InfoSupplier info) {
        if (info.getS_id() == null) {
            throw new IllegalArgumentException("Supplier ID must not be null for update operation.");
        }

        if (supplierRepository.countByEmailAndSIdNot(info.getEmail(), info.getS_id()) > 0) {
            throw new RuntimeException("Another supplier with this email already exists!");
        }

        Optional<Supplier> existingSupplierOpt = supplierRepository.findById(info.getS_id());
        
        if (existingSupplierOpt.isPresent()) {
            Supplier supplierToUpdate = existingSupplierOpt.get();
            
            supplierToUpdate.setS_name(info.getS_name());
            supplierToUpdate.setEmail(info.getEmail());
            supplierToUpdate.setAddress(info.getAddress());
            supplierToUpdate.setMobile_no(info.getMobile_no());
            supplierToUpdate.setGst_no(info.getGst_no());
            supplierToUpdate.setIsActive(info.getIsActive());

            return supplierRepository.save(supplierToUpdate);
        } else {
            throw new RuntimeException("Supplier not found with ID: " + info.getS_id());
        }
    }
    @Override
    public void deleteSupplierById(Long s_id) {
        supplierRepository.deleteById(s_id);
    }

    @Override
    public Supplier getSupplierById(Long s_id) {
        return supplierRepository.findById(s_id).orElse(null);
    }

    private VoSupplier convertEntoToVo(Supplier save) {
        VoSupplier vo = new VoSupplier();
        vo.setS_id(save.getS_id());
        vo.setS_name(save.getS_name());
        vo.setEmail(save.getEmail());
        vo.setAddress(save.getAddress());
        vo.setMobile_no(save.getMobile_no());
        vo.setGst_no(save.getGst_no());
        vo.setIsActive(save.getIsActive());
        vo.setCreatedBy(save.getCreatedBy());
        vo.setCreatedDate(save.getCreatedDate());
        vo.setLastModifiedBy(save.getLastModifiedBy());
        vo.setLastModifiedDate(save.getLastModifiedDate());
        return vo;
    }

    private Supplier convertInfoToEnt(InfoSupplier info) {
        Supplier ent = new Supplier();
        if (info.getS_id() != null) {
            ent.setS_id(info.getS_id());
        }
        ent.setS_name(info.getS_name());
        ent.setEmail(info.getEmail());
        ent.setAddress(info.getAddress());
        ent.setMobile_no(info.getMobile_no());
        ent.setGst_no(info.getGst_no());
        ent.setIsActive(info.getIsActive());
        return ent;
    }
}