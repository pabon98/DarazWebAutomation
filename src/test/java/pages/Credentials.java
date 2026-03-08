package pages;

import io.github.cdimascio.dotenv.Dotenv;

public class Credentials {
    Dotenv dotenv = Dotenv.load();

    public  String getEmailPhone(){
        String email = dotenv.get("Base_Phone");
        return  email;
    }

    public   String getPassword(){
        String password = dotenv.get("Base_Password");
        return password;
    }
}
