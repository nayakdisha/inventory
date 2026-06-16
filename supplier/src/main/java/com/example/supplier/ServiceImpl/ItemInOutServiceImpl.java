package com.example.supplier.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.supplier.Dto.InfoItemInOut;
import com.example.supplier.Dto.VoItemInOut;
import com.example.supplier.Entity.Department;
import com.example.supplier.Entity.ItemInOut;
import com.example.supplier.Entity.ItemTransaction;
import com.example.supplier.Repository.DepartmentRepository;
import com.example.supplier.Repository.ItemInOutRepository;
import com.example.supplier.Repository.ItemTransactionRepository;
import com.example.supplier.Service.ItemInOutService;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class ItemInOutServiceImpl implements ItemInOutService {

    @Autowired private ItemInOutRepository itemInOutRepository;
    @Autowired private ItemTransactionRepository itemTransactionRepository;
    @Autowired private DepartmentRepository departmentRepository;

    @Override
    public List<VoItemInOut> getAllItemInOut() {
        List<ItemInOut> iteminOuts = itemInOutRepository.findAll();
        List<VoItemInOut> voList = new ArrayList<>();
        for (ItemInOut iteminOut : iteminOuts) {
            voList.add(convertEntToVo(iteminOut));
        }
        return voList;
    }

    @Override
    public VoItemInOut saveItemInOut(InfoItemInOut info) {
        // 1. Stock Summary Fetch
        ItemTransaction summary = itemTransactionRepository.findById(info.getItemTransaction().getId())
                .orElseThrow(() -> new RuntimeException("Transaction summary not found"));

        // 2. Stock Math Logic
        if ("In".equalsIgnoreCase(info.getType())) {
            summary.setQty(summary.getQty() + info.getQty());
        } else {
            if (summary.getQty() < info.getQty()) throw new RuntimeException("Insufficient stock!");
            summary.setQty(summary.getQty() - info.getQty());
        }
        itemTransactionRepository.save(summary);

        // 3. Save History
        ItemInOut history = convertInfoToEnt(info);
        return convertEntToVo(itemInOutRepository.save(history));
    }private ItemInOut convertInfoToEnt(InfoItemInOut info) {
        ItemInOut ent = new ItemInOut();
        
        ItemTransaction summary = itemTransactionRepository.findById(info.getItemTransaction().getId())
                .orElseThrow(() -> new RuntimeException("Transaction summary not found"));
        
        ent.setItemTransaction(summary);
        ent.setItem(summary.getItem());
        ent.setCategory(summary.getCategory());
        
        // --- FIXED LOGIC ---
        if ("In".equalsIgnoreCase(info.getType())) {
            ent.setSupplier(summary.getSupplier());
            ent.setDepartment(null); // 'In' ke liye department khali
        } else {
            // Yahan 'Out' ke liye department set karein
            if (info.getDepartment() != null && info.getDepartment().getD_id() != null) { 
                Department dept = departmentRepository.findById(info.getDepartment().getD_id())
                        .orElseThrow(() -> new RuntimeException("Department not found!"));
                ent.setDepartment(dept);
            }
            ent.setSupplier(null); // 'Out' ke liye supplier khali
        }
        
        ent.setQty(info.getQty());
        ent.setType(info.getType());
 
        ent.setCreatedDate(java.time.LocalDateTime.now());
        
        return ent;
    }
    private VoItemInOut convertEntToVo(ItemInOut i) {
        VoItemInOut vo = new VoItemInOut();
        vo.setId(i.getId());
        vo.setQty(i.getQty());
        vo.setType(i.getType());
        vo.setItem(i.getItem());
        vo.setCategory(i.getCategory());
        vo.setSupplier(i.getSupplier());
        vo.setDepartment(i.getDepartment()); // Mapping added
        vo.setItemTransaction(i.getItemTransaction());
        vo.setCreatedDate(i.getCreatedDate());
        vo.setCreatedBy(i.getCreatedBy());
        vo.setLastModifyBy(i.getLastModifyBy());
        vo.setCreatedDate(i.getCreatedDate());
        vo.setLastModifyDate(i.getLastModifyDate());
        return vo;
    }

    // --- Baaki Methods ---
    @Override
    public ItemInOut updateItemInOut(InfoItemInOut info) {
        ItemInOut tx = itemInOutRepository.findById(info.getId())
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        ItemTransaction item = tx.getItemTransaction();

        // 1. Revert old effect
        if ("In".equalsIgnoreCase(tx.getType())) item.setQty(item.getQty() - tx.getQty());
        else item.setQty(item.getQty() + tx.getQty());

        // 2. Apply new effect
        if ("In".equalsIgnoreCase(info.getType())) {
            item.setQty(item.getQty() + info.getQty());
            tx.setSupplier(item.getSupplier()); // In case of In, reset to supplier
            tx.setDepartment(null);            // Remove department if changed to In
        } else {
            if (item.getQty() < info.getQty()) throw new RuntimeException("Insufficient stock!");
            item.setQty(item.getQty() - info.getQty());
            
            // Logic to update Department if 'Out'
            if (info.getDepartment() != null && info.getDepartment().getD_id() != null) {
                Department dept = departmentRepository.findById(info.getDepartment().getD_id())
                        .orElseThrow(() -> new RuntimeException("Department not found!"));
                tx.setDepartment(dept);
            }
            tx.setSupplier(null); // Remove supplier if changed to Out
        }
        itemTransactionRepository.save(item);

        // 3. Update basic fields
        tx.setQty(info.getQty());
        tx.setType(info.getType());
        return itemInOutRepository.save(tx);
    }
    @Override
    public void deletedById(Long id) {
        ItemInOut tx = itemInOutRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        ItemTransaction item = tx.getItemTransaction();
        if ("In".equalsIgnoreCase(tx.getType())) item.setQty(item.getQty() - tx.getQty());
        else item.setQty(item.getQty() + tx.getQty());
        
        itemTransactionRepository.save(item);
        itemInOutRepository.deleteById(id);
    }
    
    // Placeholder for other empty methods...
    @Override public ItemInOut getItemInOutById(Long id) { return null; }
    @Override public List<ItemInOut> getCategoriesByCategory_Id(Long c_id) { return null; }
    @Override public List<ItemInOut> getSuppliersBySupplier_Id(Long s_id) { return null; }
    @Override public List<ItemInOut> getItemsByItem_Id(Long item_id) { return null; }
    @Override public List<ItemInOut> getItemTransactionbyItemTransaction_Id(Long id) { return null; }
    @Override public List<ItemInOut> getCategoriesIteminOutid(ItemInOut id) { return null; }
    @Override public List<ItemInOut> getSuppliersIteminOutid(ItemInOut id) { return null; }
    @Override public List<ItemInOut> getItemsIteminOutid(ItemInOut id) { return null; }
    @Override public List<ItemInOut> getItemTransactionssIteminOutid(ItemInOut id) { return null; }
}