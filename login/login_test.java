public class LoginTest {
    public static void main(String[] args) {
        String username = "student";
        String password = "Password123";

        if (username.equals("student") && password.equals("Password123")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
    }
}
