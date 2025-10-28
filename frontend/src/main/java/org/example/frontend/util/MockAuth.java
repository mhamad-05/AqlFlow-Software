package org.example.frontend.util;

import org.example.frontend.model.UserModel;

import java.sql.Array;

public class MockAuth {
    public static UserModel[] fillUsers(){
        UserModel[] users = new UserModel[10];
        for (int i = 0 ; i < users.length ; i++){
            users[i] = new UserModel("Test ID" + i,
                    "Test FullName"+ i,
                    "Test Email"+ i,
                    "Test Password"+ i,
                    "Test Role"+ i);
        }
        return users;
    }


    public static boolean login(UserModel [] users, String email, String password){
        for(int i = 0; i < users.length; i++){
            if(users[i].getEmail().equals(email) && users[i].getPassword().equals(password)){
                return true;
            }
        }
        return false;
    }

}
