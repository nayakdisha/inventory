package com.example.supplier.Dto;

import java.time.LocalDateTime;

public class VoDepartment {
	   private Long d_id;
	   private String name;
	    private String createdBy;
	    private LocalDateTime createdDate;
	    private String lastModifyBy;
	    public Long getD_id() {
			return d_id;
		}
		public void setD_id(Long d_id) {
			this.d_id = d_id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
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
		private LocalDateTime lastModifyDate;
	    
}
