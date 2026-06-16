package com.example.supplier.Dto;

public class VoSupplier {
    private Long s_id;
    private String s_name;
    private String email;
    private String address;
    private String mobile_no;
    private String gst_no;
    private Integer isActive;
    private java.time.LocalDateTime createdDate;	private java.time.LocalDateTime lastModifiedDate;
    public java.time.LocalDateTime getLastModifiedDate() {
		return lastModifiedDate;
	}
	public void setLastModifiedDate(java.time.LocalDateTime lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getLastModifiedBy() {
		return lastModifiedBy;
	}
	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}
	private String createdBy;
    private String lastModifiedBy;

    // ==================== GETTERS & SETTERS ====================

    public java.time.LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(java.time.LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

    public Long getS_id() {
        return s_id;
    }
    public void setS_id(Long s_id) {
        this.s_id = s_id;
    }
    public String getS_name() {
        return s_name;
    }
    public void setS_name(String s_name) {
        this.s_name = s_name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getMobile_no() {
        return mobile_no;
    }
    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }
    public String getGst_no() {
        return gst_no;
    }
    public void setGst_no(String gst_no) {
        this.gst_no = gst_no;
    }
    public Integer getIsActive() {
        return isActive;
    }
    public void setIsActive(Integer isActive) {
        this.isActive = isActive;
    }
}