package com.example.supplier.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.supplier.Entity.Supplier;
@Repository
public interface SupplierRepository extends JpaRepository<Supplier,Long>{
	boolean existsByEmail(String email);
	@Query(value = "SELECT COUNT(*) FROM supplier WHERE email = :email AND s_id <> :sId", nativeQuery = true)
    Long countByEmailAndSIdNot(@Param("email") String email, @Param("sId") Long sId);	}
