public final class TextAnalyzer {

    public static int countUniqueWords(String text){
        text = text.toLowerCase();
        String[] words = text.split("\\s+");
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            boolean isUnique = true;
            for (int j = 0; j < i; j++) {
                if (words[i].equals(words[j])){
                   isUnique = false;
                   break;
                }
            }
            if (isUnique) {
                count++;
            }
        }
        return count;
    }

    public static boolean isPalindrome(String s){
        s = s.replace(" ", "");
        s = s.toLowerCase();
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Сравниваем символы с начала и конца
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static String formatPhone(String phone){
        phone = cleanPhone(phone);
        if (!phone.contains("+")){
            phone = "+" + phone;
        }

        String countryCode = phone.substring(0, 2);
        String areaCode = phone.substring(2, 5);
        String firstPart = phone.substring(5, 8);
        String secPart = phone.substring(8, 10);
        String lastPart = phone.substring(10, 12);
        phone = countryCode + " ("+ areaCode + ") " + firstPart + "-" + secPart + "-" + lastPart;
        return phone;
    }

    private static String cleanPhone(String phone){
        phone = phone.replaceFirst("^8", "7");
        return phone.replaceAll("[^0-9+]", "");
    }
}
