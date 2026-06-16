package com.example.supplier.Service;

import java.util.List;

import com.example.supplier.Dto.InfoItemTransaction;
import com.example.supplier.Dto.VoItemtransaction;
import com.example.supplier.Entity.ItemTransaction;


public interface ItemTransactionService {
List<VoItemtransaction>getAllItemTransaction();
VoItemtransaction saveItemTransaction(InfoItemTransaction info);
ItemTransaction getItemTransaction(Long id);
ItemTransaction updateItemTransaction(InfoItemTransaction info);

void deletedById(Long id);
List<ItemTransaction >getCategoriesByCategory_Id(Long c_id);
List<ItemTransaction >getItemsbyItem_Id(Long item_id);

List<ItemTransaction>getCategoriesItemTransactionid(ItemTransaction id);
List<ItemTransaction>getItemsTransactionid(ItemTransaction id);
void deactivateItemTransaction(Long id);

}
