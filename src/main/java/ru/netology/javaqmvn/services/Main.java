package ru.netology.javaqmvn.services;
public class Main {
    public static void main(String[] args) {
        RestService count = new RestService();
        int countAnswer = count.calculate(10_000, 3_000);
        System.out.println(countAnswer + " - месяцы отдыха");


    }
}
