package com.example.supplier.Dto;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

import com.example.supplier.Entity.Category;
import com.example.supplier.Entity.Item;
import com.example.supplier.Entity.Supplier;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

public class VoItemtransaction {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "item_id", unique = true)
    private Item item;

    private Integer qty;

    @ManyToOne
    @JoinColumn(name = "c_id")
    private Category category;
    private Supplier supplier;

    // Getter aur Setter zaroor banayein
    public Supplier getSupplier() 
    { return supplier; }
    public void setSupplier(Supplier supplier) 
    { this.supplier = supplier; }
    private String createdBy;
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
    private Integer isActive;
}
