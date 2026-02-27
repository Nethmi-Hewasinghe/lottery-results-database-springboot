package com.example.lottery.service;

import com.example.lottery.LotteryResult;
import com.example.lottery.repository.LotteryResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LotteryService {

    private final LotteryResultRepository repository;

    public LotteryService(LotteryResultRepository repository) {
        this.repository = repository;
    }

    public void saveResults(List<LotteryResult> results) {
        repository.saveAll(results);
        System.out.println("Lottery results saved to database!");
    }


    public List<LotteryResult> getAllResults() {
        return repository.findAll();
    }
}
