package com.example.supplier.ServiceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.supplier.Dto.InfoItemTransaction;
import com.example.supplier.Dto.VoItemtransaction;
import com.example.supplier.Entity.ItemTransaction;

import com.example.supplier.Repository.CategoryRepository;
import com.example.supplier.Repository.ItemRepository;
import com.example.supplier.Repository.ItemTransactionRepository;
import com.example.supplier.Repository.SupplierRepository;
import com.example.supplier.Service.ItemTransactionService;

import jakarta.transaction.Transactional;

@Service
public class ItemTransactionServiceImpl implements ItemTransactionService {

    @Autowired
    private ItemTransactionRepository itemtransactionRepository;
    @Autowired private CategoryRepository categoryRepository;
    @Autowired private ItemRepository itemRepository;
    @Autowired private SupplierRepository supplierRepository;

    @Override
    public List<VoItemtransaction> getAllItemTransaction() {
        List<ItemTransaction> itemtransactions = itemtransactionRepository.findAll();
        List<VoItemtransaction> voList = new ArrayList<>();
        for (ItemTransaction itemtransaction : itemtransactions) {
            voList.add(convertEntToVo(itemtransaction));
        }
        return voList;
    }

    private VoItemtransaction convertEntToVo(ItemTransaction i) {
        VoItemtransaction vo = new VoItemtransaction();
        vo.setId(i.getId());
        vo.setItem(i.getItem());
        vo.setCategory(i.getCategory());
        vo.setQty(i.getQty());
        vo.setIsActive(i.getIsActive());
        vo.setCreatedBy(i.getCreatedBy());
        vo.setCreatedDate(i.getCreatedDate());
        vo.setLastModifyBy(i.getLastModifyBy());
        vo.setLastModifyDate(i.getLastModifyDate());
        vo.setSupplier(i.getSupplier());
        return vo;
    }

    @Transactional
    @Override
    public VoItemtransaction saveItemTransaction(InfoItemTransaction info) {
        // 1. Check if exist
        ItemTransaction ent = itemtransactionRepository.findByItem_Id(info.getItem().getId())
                .orElse(new ItemTransaction());

        if (ent.getId() == null) {
            // Item aur Category set karein
            ent.setItem(itemRepository.findById(info.getItem().getId())
                    .orElseThrow(() -> new RuntimeException("Item not found")));

            ent.setCategory(categoryRepository.findById(info.getCategory().getC_id())
                    .orElseThrow(() -> new RuntimeException("Category not found")));

            // Supplier set karein
            if (info.getSupplier() != null && info.getSupplier().getS_id() != null) {
                ent.setSupplier(supplierRepository.findById(info.getSupplier().getS_id())
                        .orElseThrow(() -> new RuntimeException("Supplier nahi mila")));
            } else {
                throw new RuntimeException("Supplier zaroori hai!");
            }
            // createdBy / createdDate ab JPA Auditing khud bhar dega
        }

        // 2. Common update logic
        ent.setQty(info.getQty());
        ent.setIsActive(1);
        // lastModifyBy / lastModifyDate ab JPA Auditing khud bhar dega

        // 3. Save and return using converter
        return convertEntToVo(itemtransactionRepository.save(ent));
    }

    @Transactional
    @Override
    public void deactivateItemTransaction(Long id) {
        // 1. Record dhoondhein
        ItemTransaction ent = itemtransactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));

        // 2. Status update karein (0 matlab Deactive)
        ent.setIsActive(0);
        // lastModifyBy / lastModifyDate ab JPA Auditing khud bhar dega

        // 3. Save karein
        itemtransactionRepository.save(ent);
    }

    @Override
    public ItemTransaction getItemTransaction(Long id) {
        return itemtransactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction record not found"));
    }

    @Override
    @Transactional
    public ItemTransaction updateItemTransaction(InfoItemTransaction info) {
        // 1. Existing record dhundo
        ItemTransaction existing = itemtransactionRepository.findById(info.getId())
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + info.getId()));

        // 2. Qty Update
        existing.setQty(info.getQty());

        // 3. Supplier Update (Optional, agar info mein supplier bheja ho)
        if (info.getSupplier() != null && info.getSupplier().getS_id() != null) {
            existing.setSupplier(supplierRepository.findById(info.getSupplier().getS_id())
                    .orElseThrow(() -> new RuntimeException("Supplier not found")));
        }

        // lastModifyBy / lastModifyDate ab JPA Auditing khud bhar dega

        // 4. Save kardo
        return itemtransactionRepository.save(existing);
    }

    @Override
    public void deletedById(Long id) {
        if (!itemtransactionRepository.existsById(id)) {
            throw new RuntimeException("Record not found");
        }
        itemtransactionRepository.deleteById(id);
    }

    @Override
    public List<ItemTransaction> getCategoriesByCategory_Id(Long c_id) {
        return null;
    }

    @Override
    public List<ItemTransaction> getItemsbyItem_Id(Long item_id) {
        return null;
    }

    @Override
    public List<ItemTransaction> getCategoriesItemTransactionid(ItemTransaction id) {
        return null;
    }

    @Override
    public List<ItemTransaction> getItemsTransactionid(ItemTransaction id) {
        return null;
    }
}