public class LogoutTest {
    public static void main(String[] args) {
        boolean userLoggedIn = true;

        if (userLoggedIn) {
            userLoggedIn = false;
        }

        System.out.println(userLoggedIn ? "Logout Failed" : "Logout Successful");
    }
}
