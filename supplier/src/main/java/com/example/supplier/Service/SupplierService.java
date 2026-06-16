package com.example.supplier.Service;

import java.util.List;

import com.example.supplier.Dto.InfoSupplier;
import com.example.supplier.Dto.VoSupplier;
import com.example.supplier.Entity.Supplier;

public interface SupplierService {
List<VoSupplier>getAllSuppliers();
VoSupplier saveSupplier(InfoSupplier info);
Supplier updateSupplier(InfoSupplier info);
void deleteSupplierById(Long s_id);
Supplier getSupplierById(Long s_id);
}
