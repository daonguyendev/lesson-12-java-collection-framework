package com.codegym.treemap;

import java.time.LocalDate;
import java.util.TreeSet;

public class HolidaysSorted {
    
    public static void main(String[] args) {
        TreeSet<LocalDate> holidays = new TreeSet<>();
        holidays.add(LocalDate.of(2025, 1, 1));
        holidays.add(LocalDate.of(2025, 5, 1));
        holidays.add(LocalDate.of(2025, 4, 30));

        System.out.println("Các ngày nghỉ lễ sắp xếp theo thời gian:");
        for (LocalDate day : holidays) {
            System.out.println(day);
        }

        System.out.println("Ngày nghỉ sớm nhất: " + holidays.first());
        System.out.println("Ngày nghỉ muộn nhất: " + holidays.last());
    }
}
