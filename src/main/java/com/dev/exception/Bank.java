package com.dev.exception;

import java.util.Scanner;

public class Bank {
    public static void main(String[] args) throws InvalidAccountNumber {
        int accountNumber = 12345;
        int accountBalance = 1000;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the account number : ");
        int userAccountNumber = sc.nextInt();

        if(accountNumber==userAccountNumber) {
            System.out.println("Valid Account Number......");

            System.out.println("Enter the amount to withdraw : ");
            int withdrawalAmount = sc.nextInt();
            sc.close();
            if(withdrawalAmount>accountBalance) {
                throw new InsufficientFundsException("Insufficient Balance in your account.........");
            } else {
                System.out.println("Amount withdrawn....");
            }
        }
        else {
            throw new InvalidAccountNumber("Account Number doesn't match");
        }
    }
}