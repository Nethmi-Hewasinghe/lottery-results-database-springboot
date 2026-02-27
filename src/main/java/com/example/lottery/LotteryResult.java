package com.example.lottery;

import jakarta.persistence.*;

@Entity
@Table(name = "lott_results")
public class LotteryResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lottery_name")
    private String lotteryName;

    @Column(name = "draw_date")
    private String drawDate;

    @Column(name = "numbers")
    private String numbers;


    public LotteryResult() {}


    public LotteryResult(String lotteryName, String drawDate, String numbers) {
        this.lotteryName = lotteryName;
        this.drawDate = drawDate;
        this.numbers = numbers;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLotteryName() { return lotteryName; }
    public void setLotteryName(String lotteryName) { this.lotteryName = lotteryName; }

    public String getDrawDate() { return drawDate; }
    public void setDrawDate(String drawDate) { this.drawDate = drawDate; }

    public String getNumbers() { return numbers; }
    public void setNumbers(String numbers) { this.numbers = numbers; }
}
