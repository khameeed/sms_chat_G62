package controller;
import static utils.Util.*;

public class AuthController {

    public void authMenu() {
        while (true) {
            System.out.println("""
                    1. Login
                    2. Registration
                    3. Exit""");
            int menu = getNum("Choose one");
            switch (menu) {
                case 1 -> login();
                case 2 -> registartion();
                case 0 -> {return;}
            }
        }
    }



    public void login() {

    }


    private void registartion() {

        String fullName = getStr("Enter full Name");
        String email = getStr("Enter email");
        String password = getStr("Enter password");



    }


}
