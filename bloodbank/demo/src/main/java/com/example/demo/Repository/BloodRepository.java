package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.BloodEntity;
public interface BloodRepository extends JpaRepository<BloodEntity,Integer> {

    
} 