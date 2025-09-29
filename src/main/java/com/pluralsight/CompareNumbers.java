package com.pluralsight;

public class CompareNumbers {
    public static void main(String[] args) {
        //main code goes here
        int number = -13;
        boolean result_even = isEven(number);
        System.out.println("is even?" + " " + result_even);

        boolean result_positive = isPositive(number);
        System.out.println("is positive?" + " " + result_positive);
    }
    //static methods go here

    //method to check if an number is even
    //expected return value after static, parenthesis is parameters (expected input goes here)
    public static boolean isEven(int number) {
        if (number%2 == 0) {
            return true;
        } else {
            return false;
        }
    }
    public static boolean isPositive(double number) {
        if (number > 0) {
            return true;
        } else {
            return false;
        }
    }
}
