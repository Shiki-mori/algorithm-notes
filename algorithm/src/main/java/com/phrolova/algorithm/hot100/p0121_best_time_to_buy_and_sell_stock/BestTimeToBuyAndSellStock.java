package com.phrolova.algorithm.hot100.p0121_best_time_to_buy_and_sell_stock;

public class BestTimeToBuyAndSellStock {
    public int maxProfit0(int[] prices) {
        int res = 0;
        int lowest = prices[0];

        for (int price : prices) {
            lowest = Math.min(lowest, price);
            res = Math.max(res, price - lowest);
        }

        return res;
    }

    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
    }
}
