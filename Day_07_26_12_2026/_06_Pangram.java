/*
A. Pangram
time limit per test2 seconds
memory limit per test256 megabytes
A word or a sentence in some language is called a pangram if all the characters of the alphabet of this language appear in it at least once. Pangrams are often used to demonstrate fonts in printing or test the output devices.

You are given a string consisting of lowercase and uppercase Latin letters. Check whether this string is a pangram. We say that the string contains a letter of the Latin alphabet if this letter occurs in the string in uppercase or lowercase.

Input
The first line contains a single integer n (1 ≤ n ≤ 100) — the number of characters in the string.

The second line contains the string. The string consists only of uppercase and lowercase Latin letters.

Output
Output "YES", if the string is a pangram and "NO" otherwise.

Examples
InputCopy
12
toosmallword
OutputCopy
NO
InputCopy
35
TheQuickBrownFoxJumpsOverTheLazyDog
OutputCopy
YES
*/
import java.util.*;
public class _06_Pangram {
    public static boolean checkPangram(String s) {
        if( s.length() < 26 ) return false;

        int[] map = new int[26];
        s = s.toLowerCase();
        for( int i = 0 ; i < s.length() ; i++ ) {
            map[s.charAt(i)-'a']++;
        }

        for( int i = 0 ; i < 26 ; i++ ) {
            if(map[i] <= 0) return false;
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String s = sc.next();
        
        System.out.println(checkPangram(s) ? "YES" : "NO");

        sc.close();
    }
}
