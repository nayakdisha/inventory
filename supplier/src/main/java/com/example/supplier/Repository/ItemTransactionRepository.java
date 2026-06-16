package com.example.supplier.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.supplier.Entity.ItemTransaction; // Item hata dein, zaroorat nahi hai

@Repository
public interface ItemTransactionRepository extends JpaRepository<ItemTransaction, Long> {

    // Sahi return type 'Optional<ItemTransaction>' hai
    Optional<ItemTransaction> findByItem_Id(Long itemId);
    @EntityGraph(attributePaths = {"item", "category"})
    List<ItemTransaction> findAll();
}