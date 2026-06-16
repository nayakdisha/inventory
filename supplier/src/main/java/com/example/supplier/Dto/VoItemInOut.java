package com.example.supplier.Dto;

import java.time.LocalDateTime;

import com.example.supplier.Entity.Category;
import com.example.supplier.Entity.Department;
import com.example.supplier.Entity.Item;
import com.example.supplier.Entity.ItemTransaction;
import com.example.supplier.Entity.Supplier;

public class VoItemInOut {

		 private Long id;
		    private Supplier supplier;
		    private Item item;
		    private Category category;
		    private String type;
		    private Integer qty;
		    private String createdBy;
		    private LocalDateTime createdDate;
		    private String lastModifyBy;
		    private LocalDateTime lastModifyDate;
		    private ItemTransaction itemTransaction;
		    private Department department;
			/*
			 * ------getter setter=-------
			 */

			public Department getDepartment() {
				return department;
			}

			public void setDepartment(Department department) {
				this.department = department;
			}

			public ItemTransaction getItemTransaction() {
				return itemTransaction;
			}

			public void setItemTransaction(ItemTransaction itemTransaction) {
				this.itemTransaction = itemTransaction;
			}

			public Long getId() {
				return id;
			}

			public void setId(Long id) {
				this.id = id;
			}

			public Supplier getSupplier() {
				return supplier;
			}

			public void setSupplier(Supplier supplier) {
				this.supplier = supplier;
			}

			public Item getItem() {
				return item;
			}

			public void setItem(Item item) {
				this.item = item;
			}

			public Category getCategory() {
				return category;
			}

			public void setCategory(Category category) {
				this.category = category;
			}

			public String getType() {
				return type;
			}

			public void setType(String type) {
				this.type = type;
			}

			public Integer getQty() {
				return qty;
			}

			public void setQty(Integer qty) {
				this.qty = qty;
			}

			public String getCreatedBy() {
				return createdBy;
			}

			public void setCreatedBy(String createdBy) {
				this.createdBy = createdBy;
			}

			public LocalDateTime getCreatedDate() {
				return createdDate;
			}

			public void setCreatedDate(LocalDateTime createdDate) {
				this.createdDate = createdDate;
			}

			public String getLastModifyBy() {
				return lastModifyBy;
			}

			public void setLastModifyBy(String lastModifyBy) {
				this.lastModifyBy = lastModifyBy;
			}

			public LocalDateTime getLastModifyDate() {
				return lastModifyDate;
			}

			public void setLastModifyDate(LocalDateTime lastModifyDate) {
				this.lastModifyDate = lastModifyDate;
			}
		    
	}


