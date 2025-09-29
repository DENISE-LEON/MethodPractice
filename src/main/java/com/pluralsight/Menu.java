package com.pluralsight;

public class Menu {
    public static void main(String[] args) {
    DisplayMenu();
    DisplayMenu();
    }

    public static void DisplayMenu() {
        System.out.println("=== MENU ===\n" +
                "1. Coffee - $3.99\n" +
                "2. Tea - $2.99\n" +
                "3. Cookie - $1.99");
    }
}
