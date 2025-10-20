package com.codegym.treemap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class PriceFinder {
    
    public static void main(String[] args) {
        NavigableMap<Double, String> priceMap = new TreeMap<>();
        priceMap.put(19.99, "Trà sữa truyền thống");
        priceMap.put(29.50, "Trà sữa socola");
        priceMap.put(25.00, "Trà sữa matcha");
        for (Double key : priceMap.keySet()) {
            String value = priceMap.get(key);
            System.out.println(key + " = " + value);
        }

        double budget = 26.0;
        System.out.println("Sản phẩm phù hợp gần nhất với ngân sách " + budget + " VND là:");
        System.out.println(priceMap.floorEntry(budget)); // lấy giá thấp nhất ≤ budget
    }
}
