public class InvalidLoginTest {
    public static void main(String[] args) {
        String username = "student";
        String password = "WrongPassword";

        if (username.equals("student") && password.equals("Password123")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed - Invalid credentials");
        }
    }
}
