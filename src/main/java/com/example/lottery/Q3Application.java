package com.example.lottery;

import com.example.lottery.service.LotteryService;
import com.example.lottery.util.LotteryReader;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class Q3Application implements CommandLineRunner {

    private final LotteryService lotteryService;

    public Q3Application(LotteryService lotteryService) {
        this.lotteryService = lotteryService;
    }

    public static void main(String[] args) {
        SpringApplication.run(Q3Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        List<LotteryResult> results = LotteryReader.fetchResults();
        lotteryService.saveResults(results);
    }
}
