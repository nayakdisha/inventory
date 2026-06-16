package com.example.supplier.Service;

import java.util.List;

import com.example.supplier.Dto.InfoItem;
import com.example.supplier.Dto.VoItem;
import com.example.supplier.Entity.Item;

public interface ItemService {
List<VoItem>getAllItemns();
VoItem saveItem(InfoItem info);
Item getItemById(Long id);
Item updateItem(InfoItem info);
void deletedById(Long id);

List<Item>getCategoriesByCategory_Id(Long c_id);
List<Item>getCategoriesItemid(Item id);
}
