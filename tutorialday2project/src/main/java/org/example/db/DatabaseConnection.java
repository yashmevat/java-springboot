package org.example.db;

import java.util.*;

public class DatabaseConnection {
    private List<String> users;

    public void init(){
        users = new ArrayList<>();
        System.out.println("db connected");
    }

    public List<String> getUsers(){
        return users;
    }

    public void addUser(String user){
        users.add(user);
    }

    public void cleanup(){
        System.out.println("DB disconnected");
    }
}
