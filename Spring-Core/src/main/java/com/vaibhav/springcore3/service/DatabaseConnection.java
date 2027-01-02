package com.vaibhav.springcore3.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnection {
    public DatabaseConnection(){
        System.out.println("DatabaseConnection Created");
    }

    @PostConstruct
    public void connectDb(){
        System.out.println("Database Connected");
    }

    @PreDestroy
    public void disconnectDB(){
        System.out.println("Database Disconnected");
    }
}
/*
Task 4: DatabaseConnection
Create DatabaseConnection.java.

Requirements:
- Constructor prints "DatabaseConnection Created".
- Use @PostConstruct to print "Database Connected".
- Use @PreDestroy to print "Database Disconnected".
 */