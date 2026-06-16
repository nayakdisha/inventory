package com.example.supplier.Service;

import java.util.List;
import com.example.supplier.Dto.InfoCategory;
import com.example.supplier.Dto.VoCategory;
import com.example.supplier.Entity.Category;

public interface CategoryService {
    // 1. List<VoCategory> getAllCategories() -> [List<VoSupplier> getAllSuppliers() के जैसा]
    List<VoCategory> getAllCategories();

    // 2. VoCategory saveCategory(InfoCategory info) -> [VoSupplier saveSupplier(...) के जैसा]
    VoCategory saveCategory(InfoCategory info);

    // 3. Category updateCategory(InfoCategory info) -> [Supplier updateSupplier(...) के जैसा]
    Category updateCategory(InfoCategory info);

    // 4. void deleteCategoryById(Long cId) -> [void deleteSupplierById(...) के जैसा]
    void deleteCategoryById(Long c_id);

    // 5. Category getCategoryById(Long cId) -> [Supplier getSupplierById(...) के जैसा]
    Category getCategoryById(Long c_id);
}