package com.example.phongnmph62216_java5_kiemtra.task;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import com.example.phongnmph62216_java5_kiemtra.service.SachService;

@Component
@RequiredArgsConstructor
@Slf4j
public class SchedulingTask {
    private static final DateTimeFormatter dateTimeFormatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final SachService sachService; // Sử dụng SachService thay cho ProductService

    // Chạy mỗi 30 giây
    @Scheduled(cron = "*/30 * * * * ?")
    public void scheduleTaskWithCronExpression() {
        log.info("Thời gian hiện tại: {}", dateTimeFormatter.format(LocalDateTime.now()));
        log.info("Số lượng mã sách trong kho: {}", sachService.getAllSach().size());
    }
}
