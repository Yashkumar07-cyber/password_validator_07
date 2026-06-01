public class UserAccount {
    // sirf private access use hua haii jisee koi bhi change kar payee
    private String username;
    private String password;

    public UserAccount(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { // username display ke liye  get kar rhaa haii
        return username;
    }

    public String getPassword() {// password display ke liye get kar raha haii
        return password;
    }
}