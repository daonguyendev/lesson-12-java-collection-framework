package com.codegym.map;

import java.util.HashMap;
import java.util.Map;

public class ConfigurationSettings {

    public static void main(String[] args) {
        Map<String, String> config = new HashMap<>();
        config.put("db.url", "jdbc:mysql://localhost:3306/app_db");
        config.put("db.username", "root");
        config.put("db.password", "123456");
        config.put("app.mode", "production");

        System.out.println("Kết nối DB: " + config.get("db.url"));
    }
}
