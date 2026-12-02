package Assignment;


class Login {

    String username;
    String password;

    // Constructor
    Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

   
    boolean checkLogin() {
        if (username.equals("admin") && password.equals("1234")) {
            return true;
        } else {
            return false;
        }
    }
}