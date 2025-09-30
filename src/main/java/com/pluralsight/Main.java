package com.pluralsight;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter your Name (First Last): ");
        String name = keyboard.nextLine();

        String[] fullName = name.split(" ");
        String firstName = fullName[0];
        String lastName = fullName[1];

        System.out.print("Enter the day (MM/DD/YYYY): ");
        String typedDate = keyboard.nextLine();

        String[] date = typedDate.split("/");
        int month = Integer.parseInt(date[0]);
        int day = Integer.parseInt(date[1]);
        int year = Integer.parseInt(date[2]);

        LocalDate loadedDate = LocalDate.of(year, month, day);
        System.out.print("Enter the Amount: ");
        String amount = keyboard.nextLine();

        System.out.printf("%s reserved for %s under %s, %s", amount, loadedDate, lastName, firstName);
    }
}
