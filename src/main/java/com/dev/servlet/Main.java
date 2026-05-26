package com.dev.servlet;

import org.apache.catalina.startup.Tomcat;

public class Main {
    public static void main(String[] args) throws Exception {
        Tomcat  tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.start();
        tomcat.getServer().await();
    }
}
