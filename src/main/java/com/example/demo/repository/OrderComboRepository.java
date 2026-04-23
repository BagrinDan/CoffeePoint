package com.example.demo.repository;


import com.example.demo.model.entity.ComboOrderEntity;
import com.example.demo.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderComboRepository extends JpaRepository<ComboOrderEntity, Long> {
}
