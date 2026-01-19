package S.fixed;

public class LoginRegister {

    private ValidateUser validator;

    public LoginRegister() {
        this.validator = new ValidateUser();
    }
    public boolean registerUser(String username, String password) {
        if (validator.validateUsername(username) && validator.validatePassword(password)) {
            
            return true;
        }
        return false;
    }

    public boolean loginUser(String username, String password) {
        if (validator.validateUsername(username) && validator.validatePassword(password)) {
            
            return true;
        }
        return false;
    }



}
