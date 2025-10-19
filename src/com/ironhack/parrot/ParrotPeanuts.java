package com.ironhack.parrot;

import java.util.Scanner;

public class ParrotPeanuts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String food;

        while (true) {
            askForFood();

            System.out.print("What food do you give to the parrot?");
            food = sc.nextLine().toLowerCase();

            if (food.equals("peanuts")){
                fallAsleep();
                break;
            }
        }
    }

    private static void fallAsleep() {
        System.out.println("Parrot: 'zzzzZzzZZzzz'");
    }

    private static void askForFood() {
        System.out.println("Parrot: 'Parrot Peanuts!'");
    }
}
