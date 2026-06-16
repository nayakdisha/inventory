package com.example.supplier.Entity;

import java.util.Date;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "item")
@EntityListeners(AuditingEntityListener.class)
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 500)
    private String name;

    @Column(name = "isActive")
    private Integer isActive = 1;

    // --- Auditing Fields ---

    @CreatedBy
    @Column(name = "createdBy", length = 200, updatable = false)
    private String createdBy;

    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "createdDate", updatable = false)
    private Date createdDate;

    @LastModifiedBy // यह आपके 'lastmodifyBy' फील्ड के साथ जुड़ जाएगा
    @Column(name = "lastmodifyBy", length = 500)
    private String lastmodifyBy;

    @LastModifiedDate // यह आपके 'lastmodifyDate' फील्ड के साथ जुड़ जाएगा
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "lastmodifyDate")
    private Date lastmodifyDate;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "c_id", referencedColumnName = "c_id")
    private Category category;
 

    // Getters and Setters
   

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

    public String getLastmodifyBy() { return lastmodifyBy; }
    public void setLastmodifyBy(String lastmodifyBy) { this.lastmodifyBy = lastmodifyBy; }

    public Date getLastmodifyDate() { return lastmodifyDate; }
    public void setLastmodifyDate(Date lastmodifyDate) { this.lastmodifyDate = lastmodifyDate; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}