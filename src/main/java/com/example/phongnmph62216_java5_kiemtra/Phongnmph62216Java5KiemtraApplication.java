package com.example.phongnmph62216_java5_kiemtra;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class Phongnmph62216Java5KiemtraApplication {

    public static void main(String[] args) {
        SpringApplication.run(Phongnmph62216Java5KiemtraApplication.class, args);
        System.out.printf("chay thanh cong");
    }

}
