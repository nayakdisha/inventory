package com.example.supplier.ServiceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.supplier.Dto.InfoItem;
import com.example.supplier.Dto.VoItem;
import com.example.supplier.Entity.Category;
import com.example.supplier.Entity.Item;
import com.example.supplier.Repository.CategoryRepository;
import com.example.supplier.Repository.ItemRepository;
import com.example.supplier.Service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public VoItem saveItem(InfoItem info) {
        Item itemObj = convertInfoToEnt(info);
        if (itemObj.getCreatedBy() == null) {
            itemObj.setCreatedBy("Admin");
        }
        if (itemObj.getLastmodifyBy() == null) {
            itemObj.setLastmodifyBy("Admin");
        }
        Item savedItem = itemRepository.save(itemObj);
        return convertEntToVo(savedItem);
    }

    private Item convertInfoToEnt(InfoItem info) {
        Item ent = new Item();
        ent.setId(info.getId());
        ent.setName(info.getName());
        ent.setCreatedBy(info.getCreatedBy());
        ent.setCreatedDate(info.getCreatedDate());
        ent.setIsActive(info.getIsActive());
        ent.setLastmodifyDate(info.getLastmodifyDate());
        ent.setLastmodifyBy(info.getLastmodifyBy());
        
        if (info.getCategory() != null && info.getCategory().getC_id() != null) {
            Category cat = categoryRepository.findById(info.getCategory().getC_id())
                             .orElseThrow(() -> new RuntimeException("Category not found with ID: " + info.getCategory().getC_id()));
            ent.setCategory(cat);
        }
        return ent;
    }

    private VoItem convertEntToVo(Item item) {
        VoItem vo = new VoItem();
        vo.setId(item.getId());
        vo.setName(item.getName());
        vo.setCategory(item.getCategory());
        vo.setCreatedDate(item.getCreatedDate());
        vo.setIsActive(item.getIsActive());
        vo.setLastmodifyDate(item.getLastmodifyDate());
        vo.setLastModifyBy(item.getLastmodifyBy());
        vo.setCreatedBy(item.getCreatedBy()); 
        
        return vo;
    }

    @Override
    public List<VoItem> getAllItemns() {
        List<Item> items = itemRepository.findAll();
        List<VoItem> voList = new ArrayList<>();
        for (Item item : items) {
            voList.add(convertEntToVo(item));
        }
        return voList;
    }

    @Override
    public List<Item> getCategoriesByCategory_Id(Long c_id) {
        return itemRepository.findByCategory_c_id(c_id);
    }

    @Override 
    public Item getItemById(Long id) { return itemRepository.findById(id).orElse(null); }

    @Override
    public Item updateItem(InfoItem info) {
        Item existingItem = itemRepository.findById(info.getId())
                .orElseThrow(() -> new RuntimeException("Item not found"));
                
        existingItem.setName(info.getName());
        existingItem.setIsActive(info.getIsActive());
        existingItem.setLastmodifyBy(info.getLastmodifyBy());
        
        // Date conversion logic
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.util.Date date = java.sql.Timestamp.valueOf(now);
        existingItem.setLastmodifyDate(date); 
        
        if (info.getCategory() != null && info.getCategory().getC_id() != null) {
            Category cat = categoryRepository.findById(info.getCategory().getC_id())
                             .orElseThrow(() -> new RuntimeException("Category not found"));
            existingItem.setCategory(cat);
        }
        
        return itemRepository.save(existingItem);
    }

    @Override public void deletedById(Long id) {}
    @Override public List<Item> getCategoriesItemid(Item id) { return null; }
}