package com.dev.string;

import java.util.stream.Collectors;

public class Example {
    public static void main(String[] args) {
       String str = "Deepika";
       str = str.chars().distinct().mapToObj(s->String.valueOf((char)s)).collect(Collectors.joining());
       System.out.println(str);
    }
}