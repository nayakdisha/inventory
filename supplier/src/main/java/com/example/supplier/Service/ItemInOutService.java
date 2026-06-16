package com.example.supplier.Service;

import java.util.List;

import com.example.supplier.Dto.InfoItemInOut;
import com.example.supplier.Dto.VoItemInOut;
import com.example.supplier.Entity.ItemInOut;

public interface ItemInOutService {
List<VoItemInOut>getAllItemInOut();
VoItemInOut saveItemInOut(InfoItemInOut info);
ItemInOut getItemInOutById(Long id);
ItemInOut updateItemInOut(InfoItemInOut info);
void deletedById(Long id);


List<ItemInOut>getCategoriesByCategory_Id(Long c_id);
List<ItemInOut>getSuppliersBySupplier_Id(Long s_id);
List<ItemInOut>getItemsByItem_Id(Long item_item_id);
List<ItemInOut>getItemTransactionbyItemTransaction_Id(Long id);

List<ItemInOut>getCategoriesIteminOutid(ItemInOut id);
List<ItemInOut>getSuppliersIteminOutid(ItemInOut id);
List<ItemInOut>getItemsIteminOutid(ItemInOut id);
List<ItemInOut>getItemTransactionssIteminOutid(ItemInOut id);
}
