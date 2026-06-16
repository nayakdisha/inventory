package com.example.supplier.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.supplier.Entity.ItemInOut;
@Repository
public interface ItemInOutRepository extends JpaRepository<ItemInOut,Long>{

}
