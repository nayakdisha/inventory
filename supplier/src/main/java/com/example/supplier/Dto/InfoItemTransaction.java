package com.example.supplier.Dto;

import java.time.LocalDateTime;

import com.example.supplier.Entity.Category;
import com.example.supplier.Entity.Item;
import com.example.supplier.Entity.Supplier;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class InfoItemTransaction {
	private Long id;

    @NotNull(message = "Item is required")
    private Item item;

    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer qty = 0;

    @NotNull(message = "Category is required")
    private Category category;

    @Size(max = 50, message = "CreatedBy name is too long")
    private String createdBy;
    private Supplier supplier;

    // Getter aur Setter zaroor banayein
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
    private LocalDateTime createdDate;
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Item getItem() {
		return item;
	}

	public void setItem(Item item) {
		this.item = item;
	}

	public Integer getQty() {
		return qty;
	}

	public void setQty(Integer qty) {
		this.qty = qty;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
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

	public Integer getIsActive() {
		return isActive;
	}

	public void setIsActive(Integer isActive) {
		this.isActive = isActive;
	}

	private String lastModifyBy;
    private LocalDateTime lastModifyDate;

    @Min(0) @Max(1)
    private Integer isActive = 1;

    // Getters and Setters ...
}
