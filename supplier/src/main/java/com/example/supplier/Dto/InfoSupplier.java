package com.example.supplier.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class InfoSupplier {

    private Long s_id;

    @NotBlank(message = "Supplier name is mandatory and cannot be blank.")
    @Size(min = 2, max = 200, message = "Supplier name must be between 2 and 200 characters.")
    private String s_name;

    // लेकिन अगर यूजर ईमेल भरे, तो वो सही फॉर्मेट में होना चाहिए
    @Email(message = "Please provide a valid email address (e.g., supplier@company.com).")
    @Size(max = 200, message = "Email cannot exceed 200 characters.")
    private String email;

    @NotBlank(message = "Address is mandatory.")
    @Size(max = 250, message = "Address cannot exceed 250 characters.")
    private String address;

    @NotBlank(message = "Mobile number is mandatory.")
    // 3) बॉस की रिक्वायरमेंट: हमेशा 10 डिजिट का शुद्ध नंबर (कोई +91 या कंट्री कोड नहीं)
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits.")
    private String mobile_no;

    // 4) GST नंबर अब OPTIONAL है (यहाँ से भी @NotBlank हटा दिया गया है)
    // लेकिन अगर यूजर भरे, तो ही इंडियन GSTIN फॉर्मेट चेक होगा
    @NotBlank(message = "Gst number is mandatory.")
    private String gst_no;

    @NotNull(message = "Status (isActive) must be specified.")
    private Integer isActive; 
    private java.time.LocalDateTime createdDate;
    private java.time.LocalDateTime lastModifiedDate;
    public java.time.LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(java.time.LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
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