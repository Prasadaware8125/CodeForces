import java.io.*;
public class _01_Translation {
    public static boolean isPalindrome(String s1, String s2) {
        if( s1.length() != s2.length() ) {
            return false;
        }
        int l = 0, r = s2.length()-1;
        while (l < s1.length() && r >= 0) {
            if( s1.charAt(l) != s2.charAt(r) ) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String s1 = br.readLine();
        String s2 = br.readLine();

        System.out.println(isPalindrome(s1, s2) ? "YES" : "NO");
    }
}