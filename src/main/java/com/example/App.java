package com.example;

public class App {
    public String checkOddEven(int number) {
        // A number is even if the remainder of division by 2 is 0
        return (number % 2 == 0) ? "Even" : "Odd";
    }

    public static void main(String[] args) {
        App app = new App();
        int testNum = 10;
        System.out.println(testNum + " is " + app.checkOddEven(testNum));
    }
}
