package com.example.phongnmph62216_java5_kiemtra.entity;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tacgia")



// id INT IDENTITY(1,1) PRIMARY KEY,
//    ma_tac_gia NVARCHAR(20),
//    ten_tac_gia NVARCHAR(255),
//    ngay_sinh DATE,
//    quoc_tich NVARCHAR(100),
//    mo_ta TEXT
public class TacGia {

        @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String maTacGia;
    private String tenTacGia;
    private LocalDate ngaySinh;
    private String quocTich;
    private String moTa;


    @OneToMany(mappedBy = "tacgia", cascade = CascadeType.ALL, orphanRemoval = true)
    List<Sach> sachs = new ArrayList<Sach>();
}
