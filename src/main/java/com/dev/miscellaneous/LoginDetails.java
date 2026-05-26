package com.dev.miscellaneous;


import java.util.Scanner;

public class LoginDetails
{
    public static void usernameChecker(String username)
    {
        if(!username.endsWith(".com") || !username.contains("@"))
        {
            throw new RuntimeException("Invalid username.. please use email ID for username");
        }
    }

    public static String passwordChecker(String password)
    {
        if(password.length() >= 8)
        {
            if(password.contains("@") || password.contains("!") || password.contains("#")
                    || password.contains("$") || password.contains("%") ||  password.contains("^")
                    || password.contains("&") || password.contains("*") || password.contains("?"))
            {
                if(password.contains("1") || password.contains("2") || password.contains("3")
                        || password.contains("4") || password.contains("5") || password.contains("6")
                        || password.contains("7") || password.contains("8") || password.contains("9") || password.contains("0"))
                {
                    return password;
                }
                else
                {
                    throw new RuntimeException("Invalid password... please use atleast 1 numeric value");
                }
            }
            else
            {
                throw new RuntimeException("Invalid password... please use atleast 1 character");
            }
        }
        else
        {
            throw new RuntimeException("Invalid password.. Character Length should be 8");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine().replaceAll("\\s+","");
        usernameChecker(username);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        passwordChecker(password);

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

}