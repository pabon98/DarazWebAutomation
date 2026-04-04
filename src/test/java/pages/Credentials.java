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

    public String getInvalidEmail(){
        String invalid_email = dotenv.get("Invalid_Email");
        return invalid_email;
    }

    public String getInvalidPassword(){
        String invalid_password = dotenv.get("Invalid_Password");
        return invalid_password;
    }

    public String getInvalidPhone(){
        String invalid_phone = dotenv.get("Invalid_Phone");
        return invalid_phone;
    }

}
