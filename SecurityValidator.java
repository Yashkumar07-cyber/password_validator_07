public class SecurityValidator {

    public boolean isValid(String password) {
        if (password.length() < 8) {// check karta haii ki 8 length se kam nah ho
            return false;
        }

        boolean hasDigit = false;
        boolean hasUpper = false;

        for (int i = 0; i < password.length(); i++) {// har char check kar rha haii
            char c = password.charAt(i);// char nikal raha haii bari bari

            if (Character.isDigit(c)) {// check kar raha hai digit hai kya
                hasDigit = true;
            }
            if (Character.isUpperCase(c)) {// check kar raha haii uppercase hai kyaa 
                hasUpper = true;
            }
        }

        if (!hasDigit) {// nahi haii toh invalid 
            return false;
        }
        if (!hasUpper) {//nahi hai toh ivalid
            return false;
        }

        return true;// sab sahi hai toh thik haiii
    }
}