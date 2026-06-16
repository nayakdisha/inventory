package com.example.supplier.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.supplier.Dto.InfoCategory;
import com.example.supplier.Dto.InfoDepartment;
import com.example.supplier.Dto.InfoItem;
import com.example.supplier.Dto.InfoItemInOut;
import com.example.supplier.Dto.InfoItemTransaction;
import com.example.supplier.Dto.InfoSupplier;
import com.example.supplier.Dto.VoCategory;
import com.example.supplier.Dto.VoDepartment;
import com.example.supplier.Dto.VoItem;
import com.example.supplier.Dto.VoItemInOut;
import com.example.supplier.Dto.VoItemtransaction;
import com.example.supplier.Dto.VoSupplier;
import com.example.supplier.Entity.Category;
import com.example.supplier.Entity.Item;
import com.example.supplier.Entity.ItemInOut;
import com.example.supplier.Entity.ItemTransaction;
import com.example.supplier.Entity.Supplier;
import com.example.supplier.Service.CategoryService;
import com.example.supplier.Service.DepartmentService;
import com.example.supplier.Service.ItemInOutService;
import com.example.supplier.Service.ItemService;
import com.example.supplier.Service.ItemTransactionService;
import com.example.supplier.Service.SupplierService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "*")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private ItemService itemService;

    @Autowired
    private ItemTransactionService service;
    @Autowired
    private ItemInOutService itemInOutService;
    @Autowired
    private DepartmentService departmentService;
    // 1. Get All Suppliers
    @GetMapping("/suppliers")
    public List<VoSupplier> getAllSuppliers() { 
        return supplierService.getAllSuppliers(); 
    }

    // 2. Get Supplier By ID
    @GetMapping("/suppliers/{id}")
    public Supplier getSupplierById(@PathVariable(value = "id") Long id) { 
        return supplierService.getSupplierById(id); 
    }

    // 3. Save Supplier (POST)
    @PostMapping("/suppliers")
    public VoSupplier saveSupplier(@Valid @RequestBody InfoSupplier info) { 
        return supplierService.saveSupplier(info); 
    }

    // 4. Update Supplier using PUT (Standard Way)
    @PutMapping("/suppliers/{id}")
    public ResponseEntity<VoSupplier> updateSupplier(@PathVariable Long id, @Valid @RequestBody InfoSupplier info) {
        info.setS_id(id); 
        Supplier updatedEntity = supplierService.updateSupplier(info);
        if (updatedEntity != null) {
            return new ResponseEntity<>(convertEntoToVo(updatedEntity), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 5. Update Supplier using POST (Your Required Way - URL Fixed)
    // ◄─── यहाँ रास्ता बदल दिया ताकि स्प्रिंग बूट कन्फ्यूज न हो
    @PostMapping("/suppliers/update/{id}") 
    public ResponseEntity<VoSupplier> updateSupplierUsingPost(
            @PathVariable(value = "id") Long id, 
            @Valid @RequestBody InfoSupplier info) {
        
        // यूआरएल से आई हुई आईडी को जबरदस्ती डीटीओ में सेट किया
        info.setS_id(id); 
        
        Supplier updatedEntity = supplierService.updateSupplier(info);
        
        if (updatedEntity != null) {
            VoSupplier responseVo = convertEntoToVo(updatedEntity);
            return new ResponseEntity<>(responseVo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // हेल्प कनवर्टर मेथड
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
    @PostMapping("/suppliers/deactivate/{id}")
    public ResponseEntity<String> deactivateSupplier(@PathVariable(value = "id") Long id) {
        
        // 1. पहले चेक करो कि वो सप्लायर डेटाबेस में है या नहीं
        Supplier supplier = supplierService.getSupplierById(id);
        
        if (supplier != null) {
            // 2. अगर मिल गया, तो उसका स्टेटस 0 (Inactive) कर दो
            supplier.setIsActive(0);
            
            // 3. सर्विस लेयर की मदद से सीधे एंटिटी को सेव (अपडेट) करा लो
            // (इसके लिए हमें एक छोटा हेल्पर बनाना होगा या सीधे रिपॉजिटरी यूज़ कर सकते हैं)
            // यहाँ हम सीधे अपडेट लॉजिक चला रहे हैं
            
            // नोट: हम अपनी पुरानी सर्विस को कॉल करने के लिए DTO बना कर भेज सकते हैं
            com.example.supplier.Dto.InfoSupplier info = new com.example.supplier.Dto.InfoSupplier();
            info.setS_id(supplier.getS_id());
            info.setS_name(supplier.getS_name());
            info.setEmail(supplier.getEmail());
            info.setAddress(supplier.getAddress());
            info.setMobile_no(supplier.getMobile_no());
            info.setGst_no(supplier.getGst_no());
            info.setIsActive(0); // Inactive
            info.setCreatedBy(supplier.getCreatedBy());
            info.setCreatedDate(supplier.getCreatedDate());
            info.setLastModifiedBy(supplier.getLastModifiedBy());
            info.setLastModifiedDate(supplier.getLastModifiedDate());
            supplierService.updateSupplier(info);
            
            return new ResponseEntity<>("Supplier deactivated successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Supplier not found!", HttpStatus.NOT_FOUND);
        }
    }// 1. Get All Categories
    @GetMapping("/categories")
    public List<VoCategory> getAllCategories() { 
        return categoryService.getAllCategories(); 
    }

    // 2. Get Category By ID
    @GetMapping("/categories/{id}")
    public Category getCategoryById(@PathVariable(value = "id") Long id) { 
        return categoryService.getCategoryById(id); 
    }

    // 3. Save Category (POST)
    @PostMapping("/categories")
    public VoCategory saveCategory(@Valid @RequestBody InfoCategory info) { 
        return categoryService.saveCategory(info); 
    }

    // 4. Update Category using PUT (Standard Way)
    @PutMapping("/categories/{id}")
    public ResponseEntity<VoCategory> updateCategory(@PathVariable Long id, @Valid @RequestBody InfoCategory info) {
        info.setC_id(id); 
        Category updatedEntity = categoryService.updateCategory(info);
        if (updatedEntity != null) {
            return new ResponseEntity<>(convertEntToVo(updatedEntity), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 5. Update Category using POST
    @PostMapping("/categories/update/{id}") 
    public ResponseEntity<VoCategory> updateCategoryUsingPost(
            @PathVariable(value = "id") Long id, 
            @Valid @RequestBody InfoCategory info) {
        
        info.setC_id(id); 
        Category updatedEntity = categoryService.updateCategory(info);
        
        if (updatedEntity != null) {
            VoCategory responseVo = convertEntToVo(updatedEntity);
            return new ResponseEntity<>(responseVo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 6. Deactivate Category (✅ यहाँ स्पेलिंग मिस्टेक को पूरी तरह फिक्स कर दिया है)
    @PostMapping("/categories/deactivate/{id}")
    public ResponseEntity<String> deactivateCategory(@PathVariable(value = "id") Long id) {
        
        Category category = categoryService.getCategoryById(id);
        
        if (category != null) {
            InfoCategory info = new InfoCategory();
            info.setC_id(id);
            info.setCatName(category.getCatName());
            info.setIsActive(0); // स्टेटस इनएक्टिव करने के लिए 0 सेट किया
            
            categoryService.updateCategory(info);
            
            return new ResponseEntity<>("Category deactivated successfully!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Category not found!", HttpStatus.NOT_FOUND);
        }
    }

    // हेल्पर कनवर्टर मेथड
    private VoCategory convertEntToVo(Category save) {
        VoCategory vo = new VoCategory();
        vo.setC_id(save.getC_id());
        vo.setCatName(save.getCatName());
        vo.setIsActive(save.getIsActive());
        
        vo.setCreatedBy(save.getCreatedBy());
        vo.setCreatedDate(save.getCreatedDate());
        vo.setLastModifiedBy(save.getLastModifiedBy());
        vo.setLastModifiedDate(save.getLastModifiedDate());
        return vo;
    }
 // 1. सभी आइटम्स की लिस्ट
    @GetMapping("/items")
    public List<VoItem> getAllItems() {
        return itemService.getAllItemns();
    }

    // 2. ID से आइटम ढूँढना
    @GetMapping("/items/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Item item = itemService.getItemById(id);
        return item != null ? ResponseEntity.ok(item) : ResponseEntity.notFound().build();
    }

    // 3. नया आइटम सेव करना
    @PostMapping("/items")
    public VoItem saveItem(@Valid @RequestBody InfoItem info) {
        return itemService.saveItem(info);
    }

    // 4. आइटम अपडेट करना (POST)
    @PostMapping("/items/update/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @Valid @RequestBody InfoItem info) {      info.setId(id); // ID सेट करना जरूरी है
        Item updatedItem = itemService.updateItem(info);
        return updatedItem != null ? ResponseEntity.ok(updatedItem) : ResponseEntity.notFound().build();
    }

    // 5. Deactivate (Status 0)
    @PostMapping("/items/deactivate/{id}")
    public ResponseEntity<String> deactivateItem(@PathVariable Long id) {
        Item item = itemService.getItemById(id);
        if (item != null) {
            InfoItem info = convertEntityToInfo(item);
            info.setIsActive(0); // स्टेटस इनएक्टिव
            itemService.updateItem(info);
            return ResponseEntity.ok("Item deactivated successfully!");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not found!");
    }

    // हेल्पर मेथड जो एंटिटी को InfoItem DTO में बदलेगा
    private InfoItem convertEntityToInfo(Item item) {
        InfoItem info = new InfoItem();
        info.setId(item.getId());
        info.setName(item.getName());
        info.setCategory(item.getCategory());
        info.setCreatedBy(item.getCreatedBy());
        info.setCreatedDate(item.getCreatedDate());
        info.setIsActive(item.getIsActive());
        info.setLastmodifyBy(item.getLastmodifyBy());
        info.setLastmodifyDate(item.getLastmodifyDate());

        return info;
    }    
    @PostMapping("/itemtransaction")
    public ResponseEntity<?> save(@RequestBody InfoItemTransaction info) {
        try {
            if (info == null || info.getItem() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid data provided");
            }
            return ResponseEntity.ok(service.saveItemTransaction(info));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    // 2. Update existing record by ID
    @PutMapping("/itemtransaction/update/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody InfoItemTransaction info) {
        try {
            info.setId(id);
            ItemTransaction updated = service.updateItemTransaction(info);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

 // 3. Deactivate (Soft Delete) - Change PUT to POST to match other endpoints
    @PostMapping("/itemtransaction/deactivate/{id}")
    public ResponseEntity<String> deactivate(@PathVariable Long id) {
        try {
            service.deactivateItemTransaction(id);
            return ResponseEntity.ok("Item Transaction deactivated successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    // 4. Get All
    @GetMapping("/itemtransaction/all")
    public ResponseEntity<List<VoItemtransaction>> getAll() {
        return ResponseEntity.ok(service.getAllItemTransaction());
    }

    // 5. Get By ID
    @GetMapping("/itemtransaction/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getItemTransaction(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
 // 1. Get All
    @GetMapping("/iteminouts")
    public List<VoItemInOut> getAllItemInOut() {
        return itemInOutService.getAllItemInOut();
    }

    // 2. Get By ID
    @GetMapping("/iteminouts/{id}")
    public ResponseEntity<ItemInOut> getItemInOutById(@PathVariable Long id) {
        ItemInOut itemInOut = itemInOutService.getItemInOutById(id);
        return itemInOut != null ? ResponseEntity.ok(itemInOut) : ResponseEntity.notFound().build();
    }

 // 3. Save (POST) - Updated with Exception Handling
    @PostMapping("/iteminouts")
    public ResponseEntity<?> save(@Valid @RequestBody InfoItemInOut info) {
        try {
            // Debugging: Check karo frontend kya bhej raha hai
            if (info.getDepartment() != null) {
                System.out.println("DEBUG: Received Dept ID -> " + info.getDepartment().getD_id());
            } else {
                System.out.println("DEBUG: No Department in Request");
            }

            // Logic: Stock Out ke liye department zaroori hai
            if ("Out".equalsIgnoreCase(info.getType()) && 
               (info.getDepartment() == null || info.getDepartment().getD_id() == null)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Department is required for Stock Out!");
            }
            
            return ResponseEntity.ok(itemInOutService.saveItemInOut(info));
        } catch (Exception e) {
            e.printStackTrace(); // Error details console mein dekhein
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    // 4. Update (PUT)
    @PutMapping("/iteminouts/{id}")
    public ResponseEntity<ItemInOut> update(@PathVariable Long id, @Valid @RequestBody InfoItemInOut info) {
        info.setId(id);
        ItemInOut updated = itemInOutService.updateItemInOut(info);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // 5. Update (Custom POST way)
    @PostMapping("/iteminouts/update/{id}")
    public ResponseEntity<ItemInOut> updateUsingPost(@PathVariable Long id, @Valid @RequestBody InfoItemInOut info) {
        info.setId(id);
        ItemInOut updated = itemInOutService.updateItemInOut(info);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // 6. Delete
    @PostMapping("/iteminouts/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        itemInOutService.deletedById(id);
        return new ResponseEntity<>("ItemInOut record deleted successfully!", HttpStatus.OK);
    }
    
    
    
//    -----Departments---------
    
 // 1. Get All Departments
    @GetMapping("/departments")
    public ResponseEntity<List<VoDepartment>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    // 2. Get By ID
    @GetMapping("departments/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable Long id) {
        var dept = departmentService.getDepartmentById(id);
        return dept != null ? ResponseEntity.ok(dept) : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Department not found");
    }

    // 3. Save New Department
    @PostMapping("/departments")
    public ResponseEntity<?> saveDepartment(@Valid @RequestBody InfoDepartment info) {
        try {
            return ResponseEntity.ok(departmentService.saveDepartment(info));
        } catch (Exception e) {
            // Unique constraint violation handling
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Error: Department name might already exist.");
        }
    }

    // 4. Update Department
    @PutMapping("/departments/{id}")
    public ResponseEntity<?> updateDepartment(@PathVariable Long id, @Valid @RequestBody InfoDepartment info) {
        try {
            info.setD_id(id);
            return ResponseEntity.ok(departmentService.updateDepartment(info));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Update failed: " + e.getMessage());
        }
    }

    // 5. Delete Department
    @DeleteMapping("departments/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
        departmentService.deletedById(id);
        return ResponseEntity.ok("Department deleted successfully!");
    }

}
 


