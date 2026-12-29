/*
A. Amusing Joke
time limit per test2 seconds
memory limit per test256 megabytes
So, the New Year holidays are over. Santa Claus and his colleagues can take a rest and have guests at last. When two "New Year and Christmas Men" meet, thear assistants cut out of cardboard the letters from the guest's name and the host's name in honor of this event. Then the hung the letters above the main entrance. One night, when everyone went to bed, someone took all the letters of our characters' names. Then he may have shuffled the letters and put them in one pile in front of the door.

The next morning it was impossible to find the culprit who had made the disorder. But everybody wondered whether it is possible to restore the names of the host and his guests from the letters lying at the door? That is, we need to verify that there are no extra letters, and that nobody will need to cut more letters.

Help the "New Year and Christmas Men" and their friends to cope with this problem. You are given both inscriptions that hung over the front door the previous night, and a pile of letters that were found at the front door next morning.

Input
The input file consists of three lines: the first line contains the guest's name, the second line contains the name of the residence host and the third line contains letters in a pile that were found at the door in the morning. All lines are not empty and contain only uppercase Latin letters. The length of each line does not exceed 100.

Output
Print "YES" without the quotes, if the letters in the pile could be permuted to make the names of the "New Year and Christmas Men". Otherwise, print "NO" without the quotes.

Examples
InputCopy
SANTACLAUS
DEDMOROZ
SANTAMOROZDEDCLAUS
OutputCopy
YES
InputCopy
PAPAINOEL
JOULUPUKKI
JOULNAPAOILELUPUKKI
OutputCopy
NO
InputCopy
BABBONATALE
FATHERCHRISTMAS
BABCHRISTMASBONATALLEFATHER
OutputCopy
NO
Note
In the first sample the letters written in the last line can be used to write the names and there won't be any extra letters left.

In the second sample letter "P" is missing from the pile and there's an extra letter "L".

In the third sample there's an extra letter "L".
*/
import java.io.*;
import java.util.HashMap;
public class _01_Amusing_Joke {
    public static void putLetters(String s, HashMap<Character, Integer> map) {
        for( int i = 0 ; i < s.length() ; i++ ) {
            char curr = s.charAt(i);
            map.put(curr, map.getOrDefault(curr, 0)+1);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        HashMap<Character, Integer> map = new HashMap<>();

        String s1 = br.readLine();
        String s2 = br.readLine();
        String s3 = br.readLine();

        putLetters(s1, map);
        putLetters(s2, map);
        boolean flag = false;
        for( int i = 0 ; i < s3.length() ; i++ ) {
            char curr = s3.charAt(i);
            if( map.containsKey(curr) ) {
                if( map.get(curr) == 1 ) {
                    map.remove(curr);
                } else {   
                    map.put(curr, map.get(curr)-1);
                }
            } else {
                // System.out.println("NO");
                flag = true;
                break;
            }
        }

        System.out.println(map.isEmpty() && !flag ? "YES" : "NO");
    }
}
