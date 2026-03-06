package com.example.phongnmph62216_java5_kiemtra.service;


import com.example.phongnmph62216_java5_kiemtra.entity.Sach;
import com.example.phongnmph62216_java5_kiemtra.repository.SachRepo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@RequiredArgsConstructor
@Service

public class SachService {

    private final SachRepo sachRepo;

    public List<Sach> getAllSach() {
        return sachRepo.findAll();
    }

    public Page<Sach> findPaginated(int pageNo, int pageSize, String sortField, String sortDir) {
        return sachRepo.findAll(PageRequest.of(pageNo - 1,pageSize,
                        Sort.by(Sort.Direction.fromString(sortDir),sortField)));
    }

    public void deleteSachById(long id) {
        sachRepo.deleteById(id);
    }


    public void saveSach(@Valid Sach sach) {
        sachRepo.save(sach);
    }

    public Sach getSachbyID(long id) {
        return sachRepo.findById(id).get();
    }

    public void updateSach(long id, @Valid Sach sach) {
        sachRepo.save(sach);
    }

    public List<Sach> findByNameContaining(String keyword) {

        return sachRepo.findByTensachContainingIgnoreCase(keyword);
    }


    public List<Sach> sortByPrice() {
        return sachRepo.findAll(Sort.by(Sort.Direction.ASC, "gia"));
    }
}
