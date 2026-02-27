package com.example.lottery.util;

import com.example.lottery.LotteryResult;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

public class LotteryReader {

    public static List<LotteryResult> fetchResults() throws Exception {
        String url = "https://www.dlb.lk/result/6/";
        List<LotteryResult> results = new ArrayList<>();

        Document doc = Jsoup.connect(url).get();
        Elements lotteries = doc.select("div.lot_main_result");

        for (Element lottery : lotteries) {
            String name = lottery.select("h2.lot_m_re_heading").text();
            String drawInfo = lottery.select("h3.lot_m_re_date").text();

            Elements numbersEl = lottery.select("li.number_shanida.number_circle");
            StringBuilder numbers = new StringBuilder();
            for (Element num : numbersEl) {
                numbers.append(num.text()).append(" ");
            }

            LotteryResult result = new LotteryResult(name, drawInfo, numbers.toString().trim());
            results.add(result);
        }

        return results;
    }
}
