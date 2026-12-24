/*
A. George and Accommodation
time limit per test1 second
memory limit per test256 megabytes
George has recently entered the BSUCP (Berland State University for Cool Programmers). George has a friend Alex who has also entered the university. Now they are moving into a dormitory.

George and Alex want to live in the same room. The dormitory has n rooms in total. At the moment the i-th room has pi people living in it and the room can accommodate qi people in total (pi ≤ qi). Your task is to count how many rooms has free place for both George and Alex.

Input
The first line contains a single integer n (1 ≤ n ≤ 100) — the number of rooms.

The i-th of the next n lines contains two integers pi and qi (0 ≤ pi ≤ qi ≤ 100) — the number of people who already live in the i-th room and the room's capacity.

Output
Print a single integer — the number of rooms where George and Alex can move in.

Examples
InputCopy
3
1 1
2 2
3 3
OutputCopy
0
InputCopy
3
1 10
0 10
10 10
OutputCopy
2
*/
import java.io.*;
public class _03_George_and_Accommodation {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        int count = 0;
        while (n-- > 0) {
            String[] r = br.readLine().split(" ");
            int p = Integer.parseInt(r[0]);
            int q = Integer.parseInt(r[1]);

            count = q-p >= 2 ? count+=1 : count;
        }

        System.out.println(count);
    
    }
}
