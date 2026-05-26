package com.dev.miscellaneous;

import java.sql.*;
import java.util.Scanner;

public class SQLConnection
{
    public static void main(String[] args) throws Exception {
        Connection conn           = DriverManager.getConnection("jdbc:mysql://localhost:3306/sql_store","root","root");
        Statement stmt            = conn.createStatement();

        //Create table Query
        String create_table_query = "create table if not exists grocery_items (item_id int(50) UNIQUE NOT NULL, item_name varchar(100), quantity int(10), price int(10))";
        stmt.executeUpdate(create_table_query);

        //Insert grocery_items
        insertItems(conn);

        //Read grocery_items
        PreparedStatement ps;
        ps = conn.prepareStatement("select * from grocery_items");
        System.out.println("-----View All grocery_items---->");
        viewData(ps);

        //Read grocery by item_name
        Scanner sc = new Scanner(System.in);
        String item = sc.nextLine();
        sc.close();
        ps = conn.prepareStatement("select * from grocery_items where item_name=?");
        ps.setString(1, item);
        System.out.println("-----View "+item+" details---->");
        viewData(ps);

        //Update Quantity
        ps = conn.prepareStatement("update grocery_items set quantity=? where item_id=?");
        ps.setInt(1, 10);
        ps.setInt(2, 1);
        System.out.println(ps.executeUpdate()+" rows updated...");

        //Delete by id
        ps = conn.prepareStatement("delete from grocery_items where item_id=?");
        ps.setInt(1, 1);
        System.out.println(ps.executeUpdate()+" rows deleted...");
        conn.close();
    }

    private static void insertItems(Connection conn) throws SQLException {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter no of items : ");
        int noOfItems = sc.nextInt();

        for(int i=0;i<noOfItems;i++) {
            System.out.println("Enter ID : ");
            int id = sc.nextInt();
            System.out.println("Enter name : ");
            String name = sc.next();
            System.out.println("Enter quantity : ");
            int quantity = sc.nextInt();
            System.out.println("Enter price : ");
            int price = sc.nextInt();
            System.out.println("-------------------------------");
            insertQuery(id,name,quantity,price,conn);
        }
        sc.close();
    }

    private static void insertQuery(int id, String name, int quantity, int price, Connection conn) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("insert into grocery_items values (?,?,?,?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, quantity);
        ps.setInt(4, price);
        ps.executeUpdate();
        ps.close();
    }

    public static void viewData(PreparedStatement ps) throws SQLException {
        ResultSet rs = ps.executeQuery();
        while(rs.next()) {
            System.out.println("ID       : "+rs.getInt("item_id"));
            System.out.println("Name     : "+rs.getString("item_name"));
            System.out.println("Quantity : "+rs.getInt("quantity"));
            System.out.println("Price    : "+rs.getString("price"));
            System.out.println("------------------------------------------------------------");
        }
    }
}