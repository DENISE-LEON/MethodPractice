package com.pluralsight;

public class Format {
    public static void main(String[] args) {
        //defining value
        String first = "Denise ";
        String last = " Leon ";

        //calling method
        String full_name = formatName(last, first);

        //printing results
        System.out.println(full_name);
    }

public static String formatName(String last, String first) {
    return last + first;
}
}
