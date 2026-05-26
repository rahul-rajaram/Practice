package com.dev.java8;

import java.util.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class StreamPractice
{
    public static void main(String[] args) {
//        //Q. Find the longest string in a list of strings using Java streams:
//        List<String> strings = Arrays
//                .asList("apple", "banana", "cherry", "date", "grapefruit");
//
//       strings.stream().max(Comparator.comparing(String::length)).ifPresent(System.out::println);
//
//       //Q. Calculate the average age of a list of Person objects using Java streams:
//        List<Person> persons = Arrays.asList(
//                new Person("Alice", 25),
//                new Person("Bob", 30),
//                new Person("Charlie", 35)
//        );
//        persons.stream().mapToInt(Person::getAge).average().ifPresent(System.out::println);
//
//        Set<String> Int = new TreeSet<>(strings);
//        Int.stream().reduce((f,s) ->s ).ifPresent(System.out::println);


        //Array Rotation
        int [] arr  = {1, 2, 3, 4, 5};
        rotate(arr,"right",1);

    }
    public static void rotate(int [] arr,String rotation,int position){
        int [] temp = new int [arr.length];
        if(rotation.equals("right")){

            Arrays.stream(temp).forEach(System.out::print);
        }
        else{

        }
    }
}