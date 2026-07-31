package kr.ac.catholic.klifeos.commom;

public class HelperUtils {
    public static String encodeEmail(String email) {
        StringBuilder rs = new StringBuilder();
        int domainIndex = email.indexOf("@");

        for (int i = 0; i < email.length(); i++) {
            if (i == 0 || i == domainIndex - 1 || i >= domainIndex) {
                rs.append(email.charAt(i));
            } else {
                rs.append("*");
            }
        }
        return rs.toString();
    }

    public static String encodePhone(String phone) {
        StringBuilder rs = new StringBuilder();

        for (int i = 0; i < phone.length(); i++) {
            if (i >= phone.length() - 4) {
                rs.append("*");
            } else
                rs.append(phone.charAt(i));
        }

        return rs.toString();
    }

    public static String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }

    public static String normalizeString(String string) {
        return string.trim();
    }

    public static String toUpperCase(String string) {
        return string.trim().toUpperCase();
    }

    public static String normalizePhone(String phone) {
        return phone.replaceAll("\\s+", "");
    }

    public static String extractFullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    public static boolean isUsername(String username) {
        return username.matches("^[a-zA-Z0-9]+$");
    }

    public static boolean isEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public static boolean isPhone(String phone) {
        return phone.matches("^\\d{9,11}$");
    }
}
