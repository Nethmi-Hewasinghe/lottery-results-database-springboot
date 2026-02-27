package com.example.lottery.controller;

import com.example.lottery.LotteryResult;
import com.example.lottery.service.LotteryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LotteryController {

    private final LotteryService lotteryService;

    public LotteryController(LotteryService lotteryService) {
        this.lotteryService = lotteryService;
    }

    @GetMapping("/lottery")
    public List<LotteryResult> getAllResults() {
        // Fetch all lottery results from DB
        return lotteryService.getAllResults();
    }
}
