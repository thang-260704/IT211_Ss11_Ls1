package com.example.it211_ss11_ls1;

public class It211Ss11Ls1Application {
    public static void main(String[] args) {
        ShippingFeeCalculator calculator = new ShippingFeeCalculator();
        System.out.println(calculator.calculateFee(1.5, 60));
    }
}