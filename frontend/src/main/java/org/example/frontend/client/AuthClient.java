package org.example.frontend.client;
import javafx.beans.property.MapProperty;
import org.example.frontend.model.UserModel;
import org.example.frontend.util.MockAuth;
public class AuthClient {
    public static UserModel [] users = MockAuth.fillUsers();

    public static boolean login(String email, String password){
        boolean result = MockAuth.login(users,email,password);

        return result;
    }
}
