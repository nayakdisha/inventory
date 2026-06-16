package com.example.supplier.Dto;

import java.util.Date;

import com.example.supplier.Entity.Category;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class InfoItem {
	 private Long id;
	    private String name;
	    private Integer isActive = 1;
	    private String createdBy;
	    private Date createdDate;
	    private Date lastmodifyDate;
	    private String lastmodifyBy;
	  
	    // Getters and Setters
	  
		public String getLastmodifyBy() {
			return lastmodifyBy;
		}
		public void setLastmodifyBy(String lastmodifyBy) {
			this.lastmodifyBy = lastmodifyBy;
		}
		@ManyToOne
	    @JoinColumn(name = "c_id", referencedColumnName = "c_id") 
	    private Category category;
	    public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public Integer getIsActive() {
			return isActive;
		}
		public void setIsActive(Integer isActive) {
			this.isActive = isActive;
		}
		public String getCreatedBy() {
			return createdBy;
		}
		public void setCreatedBy(String createdBy) {
			this.createdBy = createdBy;
		}
		public Date getCreatedDate() {
			return createdDate;
		}
		public void setCreatedDate(Date createdDate) {
			this.createdDate = createdDate;
		}
		public Date getLastmodifyDate() {
			return lastmodifyDate;
		}
		public void setLastmodifyDate(Date lastmodifyDate) {
			this.lastmodifyDate = lastmodifyDate;
		}
		public Category getCategory() {
			return category;
		}
		public void setCategory(Category category) {
			this.category = category;
		}
		public Object getQty() {
			// TODO Auto-generated method stub
			return null;
		}
	

}
