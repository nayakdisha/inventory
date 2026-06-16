package com.example.supplier.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.supplier.Dto.InfoCategory;
import com.example.supplier.Dto.VoCategory;
import com.example.supplier.Entity.Category;
import com.example.supplier.Repository.CategoryRepository;
import com.example.supplier.Service.CategoryService;

@Service // 👈 यह एनोटेशन लगाना ज़रूरी था ताकि स्प्रिंग बूट इसे बीन (Bean) मान सके
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<VoCategory> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        List<VoCategory> voCategoryList = new ArrayList<VoCategory>();
        for (Category category : categories) {
            // सप्लायर की तरह सीधे कनवर्टर का उपयोग करके लिस्ट में ऐड किया
            voCategoryList.add(convertEntToVo(category));
        }
        return voCategoryList;
    }

    @Override
    public VoCategory saveCategory(InfoCategory info) {
        // 1. DUPLICATE CHECK: Naye record ke liye
    	if (categoryRepository.existsByCategoryName(info.getCatName())) {
            throw new RuntimeException("Category name '" + info.getCatName() + "' already exists!");
        }

        Category categoryObj = convertInfoToEnt(info);
        Category save = categoryRepository.save(categoryObj);
        return convertEntToVo(save);
    }

    @Override
    public Category updateCategory(InfoCategory info) {
        if (info.getC_id() == null) {
            throw new IllegalArgumentException("Category ID must not be null.");
        }

        // 2. DUPLICATE CHECK: Update karte waqt (Apni ID chhod kar)
        if (categoryRepository.existsByNameExcludingId(info.getCatName(), info.getC_id())) {
            throw new RuntimeException("Another category with name '" + info.getCatName() + "' already exists!");
        }

        Optional<Category> existingCategoryOpt = categoryRepository.findById(info.getC_id());
        
        if (existingCategoryOpt.isPresent()) {
            Category categoryToUpdate = existingCategoryOpt.get();
            categoryToUpdate.setCatName(info.getCatName());
            categoryToUpdate.setIsActive(info.getIsActive());

            return categoryRepository.save(categoryToUpdate);
        } else {
            throw new RuntimeException("Category not found with ID: " + info.getC_id());
        }
    
    }

    @Override
    public void deleteCategoryById(Long cId) {
        categoryRepository.deleteById(cId);
    }

    @Override
    public Category getCategoryById(Long cId) {
        return categoryRepository.findById(cId).orElse(null);
    }

    // ==================== सुधारे गए कनवर्टर मेथड्स (सप्लायर के जैसे) ====================

    private VoCategory convertEntToVo(Category save) {
        VoCategory vo = new VoCategory();
        vo.setC_id(save.getC_id());
        vo.setCatName(save.getCatName());
        vo.setIsActive(save.getIsActive());
        
        // 📅 ये चारों नए ऑडिट कॉलम्स व्यू ऑब्जेक्ट (VO) के जरिए फ्रंटएंड तक जाएंगे
        vo.setCreatedBy(save.getCreatedBy());
        vo.setCreatedDate(save.getCreatedDate());
        vo.setLastModifiedBy(save.getLastModifiedBy());
        vo.setLastModifiedDate(save.getLastModifiedDate());
        return vo;
    }

    private Category convertInfoToEnt(InfoCategory info) {
        Category ent = new Category();
        
        if (info.getC_id() != null) {
            ent.setC_id(info.getC_id());
        }
        
        ent.setCatName(info.getCatName());
        ent.setIsActive(info.getIsActive());

        // नोट: यहाँ से हम Audit fields सेट नहीं करेंगे, उन्हें JPA Auditing अपने आप संभालेगा।
        return ent;
    }
}