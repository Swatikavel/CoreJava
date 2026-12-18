package exceptionhandling;

// Create a custom Exception for invalid login credentials.
class InvalidLoginException extends Exception{
    InvalidLoginException(String message){
        super(message);
    }
}
public class LoginValidation {
    static void login (String username,String password)
        throws InvalidLoginException{
        if(!username.equals("admin")||!password.equals("12345")){
            throw new InvalidLoginException("Invalid username or password");
        }
        System.out.println("Login Successful");
    }

    public static void main(String[] args) {
        try{
            login("admin", "12345");
        } catch (InvalidLoginException e) {
            System.out.println(e.getMessage());
        }
    }
}
