package com.codegym.map;

import java.util.*;

public class ShoppingCart {
    public static void main(String[] args) {
        Map<String, Integer> cart = new HashMap<>();
        cart.put("Trà sữa", 2);
        cart.put("Bánh flan", 1);
        cart.put("Trà đào", 3);

        cart.put("Trà sữa", cart.get("Trà sữa") + 1);

        System.out.println("Số lượng trà sữa: " + cart.get("Trà sữa"));

        for (String item : cart.keySet()) {
            System.out.println(item + " - " + cart.get(item));
        }
    }
}
