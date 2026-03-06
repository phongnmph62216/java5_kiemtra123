package com.example.phongnmph62216_java5_kiemtra.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "sach")
//STT,Mã sách, Tên sách, Thể loại, Giá, Tên tác giả
public class Sach {
        @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

        @NotBlank(message = "khong dc de trong")
    private String masach;
        @NotBlank(message = "khong dc de trong")
    private String tensach;
        @NotBlank(message = "khong dc de trong")
    private String theloai;
        @NotNull(message = "khong dc de trong")
    private Double gia;

    @ManyToOne
    private TacGia tacgia;



}
