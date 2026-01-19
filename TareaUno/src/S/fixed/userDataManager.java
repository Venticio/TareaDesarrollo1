package S.fixed;

public class userDataManager {

    public static void main(String[] args) {
        LoginRegister loginRegister = new LoginRegister();

        String userName = "Carlos123";
        String password = "123";

        if(loginRegister.registerUser(userName, password)) {
            System.out.println("User registered successfully");
        } else {
            System.out.println("User registration failed");
        }

        if(loginRegister.loginUser(userName, password)) {
            System.out.println("User logged in successfully");
        } else {
            System.out.println("User login failed");
        }

        
    }

}
