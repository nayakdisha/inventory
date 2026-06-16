package com.example.supplier.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.supplier.Entity.Category;
@Repository
public interface CategoryRepository extends JpaRepository<Category,Long>{
	// 1. Simple exists method (Ye automatic kaam karega)
	@Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Category c WHERE c.catName = :catName")
	boolean existsByCategoryName(@Param("catName") String catName);
    // 2. Custom Query use karein (Ye property mismatch error ko khatam kar dega)
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Category c WHERE c.catName = :catName AND c.c_id <> :cId")
    boolean existsByNameExcludingId(@Param("catName") String catName, @Param("cId") Long cId);
}
