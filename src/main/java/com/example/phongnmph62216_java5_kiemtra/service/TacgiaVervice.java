package com.example.phongnmph62216_java5_kiemtra.service;

import com.example.phongnmph62216_java5_kiemtra.entity.TacGia;
import com.example.phongnmph62216_java5_kiemtra.repository.TacGiaRepo;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service

public class TacgiaVervice {

    private  final TacGiaRepo repo;

    public List<TacGia> getAllSach() {
        return repo.findAll();
    }
}
