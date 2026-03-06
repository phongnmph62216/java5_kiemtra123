package com.example.phongnmph62216_java5_kiemtra.repository;

import com.example.phongnmph62216_java5_kiemtra.entity.Sach;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SachRepo extends JpaRepository<Sach, Long> {
     List<Sach> findByTensachContainingIgnoreCase(String keyword);

}
