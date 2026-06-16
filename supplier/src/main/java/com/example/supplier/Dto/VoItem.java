package com.example.supplier.Dto;

import java.util.Date;

import com.example.supplier.Entity.Category;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class VoItem {

    private Long id;

    @NotBlank(message = "Item name cannot be blank")
    @Size(max = 500, message = "Name must be less than 500 characters")
    private String name;

    @NotNull(message = "isActive status is required")
    private Integer isActive = 1;

    @Size(max = 200, message = "CreatedBy name is too long")
    private String createdBy;

    private Date createdDate;
    private Date lastmodifyDate;
    private String lastModifyBy;

    @NotNull(message = "Category is required")
    private Category category;

    
    // Getters and Setters
  
    // ==================== Getters and Setters ====================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getIsActive() { return isActive; }
    public void setIsActive(Integer isActive) { this.isActive = isActive; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }

    public Date getLastmodifyDate() { return lastmodifyDate; }
    public void setLastmodifyDate(Date lastmodifyDate) { this.lastmodifyDate = lastmodifyDate; }

    public String getLastModifyBy() { return lastModifyBy; }
    public void setLastModifyBy(String lastModifyBy) { this.lastModifyBy = lastModifyBy; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}