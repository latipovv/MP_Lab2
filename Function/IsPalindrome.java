package Function;

public class IsPalindrome {

    public static boolean isPalindrome(String str) {
        return str.equals(new StringBuilder(str).reverse().toString());
    }

    public static void main(String[] args) {
        System.out.println("madam is palindrome? " + isPalindrome("madam"));
        System.out.println("hello is palindrome? " + isPalindrome("hello"));
    }
}
