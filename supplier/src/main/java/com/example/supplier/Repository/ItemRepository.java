package com.example.supplier.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.supplier.Entity.Item;
@Repository
public interface ItemRepository extends JpaRepository<Item,Long>{

	List<Item> findByCategory(Long c_id);


	// और JPQL क्वेरी लिखी है जो PropertyReferenceException नहीं देगी
	@Query("SELECT i FROM Item i WHERE i.category.c_id = :catId")
    List<Item> findByCategory_c_id(@Param("catId") Long catId);


	Object findByName(String name);
}
