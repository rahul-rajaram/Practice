package com.dev.java8;

import java.io.File;
import java.util.*;

public class PracticeMRef {

    public static int versionID = 2024;
    public int versionID1 = 450;

    public int marks(int a,int b,int c,int d,int e) {
        return a+b+c+d+e;
    }

    public static void main(String[] args) {
        PracticeMRef pr = new PracticeMRef();
        Student std = pr::marks;
        System.out.println(std.getAllMarks(80,54,96,37,45));
        System.out.println(std.marks());
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Kishore");
        map.put(2,"Kishore");
        map.put(3,"Kishore");

        Integer [] arr = {1,2,5,7,8};
        List<Integer> list = Arrays.asList(arr);
//        System.out.println(list.toString());
//        System.exit(0);

        PriorityQueue<Integer>  pq = new PriorityQueue<>();
        pq.add(78);
        pq.offer(74);
        pq.offer(45);
        pq.offer(47);
        pq.add(85);
        pq.add(0);
        Collections.addAll(pq);

        ArrayDeque<String> dq = new ArrayDeque<>();
        dq.addFirst("74");
        dq.add("75");
        dq.add("75");
    }
}