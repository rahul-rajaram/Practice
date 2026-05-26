package com.dev.miscellaneous;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Practice extends SQLConnection {

    public static void print(List<String> list) {
        System.out.println(list.toString());
    }


    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Hello");
        list.add(" World!.");
        list.add(" I'm Java Developer");
        list.add("");
        list.add(" , Sprinboot Developer too");

       list.stream().filter(s->(!s.isEmpty())).forEach(System.out::println);

    }
}