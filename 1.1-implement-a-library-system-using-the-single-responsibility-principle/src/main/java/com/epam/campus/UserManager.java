package com.epam.campus;
import java.util.List;
import java.util.ArrayList;


public class UserManager{
    private List<String> users;
    
    //Constructor
    public UserManager(){
        this.users = new ArrayList<>();
    
    }

    public void addUser(String userName){
        if(userName == null || userName.isEmpty()){
            throw new IllegalArgumentException("User name cannot be empty");

        }
        users.add(userName);
    }

    public void removeUser(String userName){
        users.remove(userName);
    }
    public List<String> getUsers(){
        return new ArrayList<>(users);
    }


} 