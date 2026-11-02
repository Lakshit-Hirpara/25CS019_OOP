public class PasswordChecker {
    public static String strength(String password) {
        int passed = 0;
        passed += password.length() >= 8 ? 1 : 0;
        passed += password.matches(".*[A-Z].*") ? 1 : 0;
        passed += password.matches(".*\\d.*") ? 1 : 0;
        passed += password.matches(".*[^a-zA-Z0-9].*") ? 1 : 0;
        return passed <= 1 ? "Weak" : passed <= 3 ? "Medium" : "Strong";
    }

    public static void main(String[] args) {
        String[] passwords = {"abc", "Abcd1234!", "abcdef12"};
        for (String password : passwords) {
            System.out.println(password + " -> length=" + (password.length() >= 8)
                    + ", uppercase=" + password.matches(".*[A-Z].*")
                    + ", digit=" + password.matches(".*\\d.*")
                    + ", special=" + password.matches(".*[^a-zA-Z0-9].*")
                    + ", strength=" + strength(password));
        }
    }
}