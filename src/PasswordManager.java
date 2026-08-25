import java.util.Random;

public final class PasswordManager {
    public static String generatePassword(int length) {
        char[] allowedChars = new char[67];
        int count = 0;
        // строчные буквы
        for (int i = 97; i < 123; i++) {
            allowedChars[count++] = ((char) i);
        }
        // заглавные буквы
        for (int i = 65; i < 91; i++) {
            allowedChars[count++] = ((char) i);
        }
        // цифры
        for (int i = 48; i < 58; i++) {
            allowedChars[count++] = ((char) i);
        }
        // спецсимволы
        char[] specialChars = {'!', '@', '#', '$', '%'};
        for (char c : specialChars) {
            allowedChars[count++] = c;
        }

        Random random = new Random();
        char[] password = new char[length];
        for (int i = 0; i < length; i++){
            int randomIndex = random.nextInt(allowedChars.length);
            password[i] = allowedChars[randomIndex];
        }
        return new String(password);
    }

    public static int checkStrength(String password){
        char[] chars = password.toCharArray();
        if (hasSpecSymbol(chars) && hasUpperCase(chars) && hasDigit(chars) && password.length() >= 8){
            return 5;
        } else if (hasUpperCase(chars) && hasDigit(chars) && password.length() >= 8) {
            return 4;
        } else if (hasDigit(chars) && password.length() >= 8) {
            return 3;
        } else if (password.length() >= 8){
            return 2;
        } else if (!password.isEmpty()){
            return 1;
        }
        return 0;
    }

    public static String encrypt(String password) {
        char[] chars = password.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] = (char)(chars[i] + 1);
        }
        return new String(chars);
    }

    private static boolean hasDigit(char[] chars) {
        for (char c : chars) {
            if (c >= '0' && c <= '9') {
                return true;
            }
        }
        return false;
    }

    private static boolean hasUpperCase(char[] chars) {
        for (char c : chars) {
            if (c >= 'A' && c <= 'Z') {
                return true;
            }
        }
        return false;
    }

    private static boolean hasSpecSymbol(char[] chars){
        for (char c : chars){
            if (c == '!' || c == '@' || c == '#' || c == '$' || c == '%'){
                return true;
            }
        }
        return false;
    }
}
