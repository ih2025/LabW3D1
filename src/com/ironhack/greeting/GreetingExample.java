package com.ironhack.greeting;

import java.util.Scanner;

public class GreetingExample {
    public static void main(String[] args) {
//        greetSimple();
//        greetWithParams("Hola", "Clase");
        System.out.println(greetWithReturn("Que pasa", "bro"));
    }

    // 1. Sin parámetros y sin return
    public static void greetSimple(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a greeting: ");
        String greeting = sc.nextLine();

        System.out.println("Enter a name: ");
        String name = sc.nextLine();

        System.out.println(greeting + " " + name);
    }

    // 2. Con parámetros y sin return
    public static void greetWithParams(String greeting, String name){
        System.out.println(greeting + " " + name);
    }

    // 3. Con parámetros y con return
    public static String greetWithReturn(String greeting, String name) {
        return greeting + " " + name;
    }
}
