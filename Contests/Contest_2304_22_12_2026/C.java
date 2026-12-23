/*
C. Minimum Difference
time limit per test1 second
memory limit per test256 megabytes
You are given two integers n
 and s
.

Construct n
 pairwise distinct positive integers whose sum is s
, such that the difference between the maximum and the minimum is as small as possible, or determine that this is impossible.

Input
Each test contains multiple test cases. The first line contains the number of test cases t
 (1≤t≤1000
). The description of the test cases follows.

The only line of each test case contains two integers n
 and s
 (1≤n≤100
, 1≤s≤109
) — the number of integers to construct and their required sum.

There is no additional restriction on the sum of n
 over all test cases.

Output
For each test case, print −1
 if no such set of positive integers exists.

Otherwise, print n
 pairwise distinct positive integers a1,a2,…,an
 whose sum is s
 and for which the difference between the maximum and the minimum is as small as possible. The integers may be printed in any order.

If there are several optimal answers, you may print any of them.

Example
InputCopy
7
1 7
3 6
4 12
4 9
2 4
5 20
1 1
OutputCopy
7
1 2 3
4 1 5 2
-1
1 3
2 3 4 5 6
1
Note
In the first test case, the only integer is 7
, so the difference is 0
.

In the second test case, there are three distinct integers, so the difference between the maximum and the minimum is at least 2
. The integers 1
, 2
, and 3
 reach this exact value.

In the third test case, the sum is 4+1+5+2=12
, and the difference between the maximum and the minimum is 5−1=4
.

In the fourth test case, even the four smallest distinct positive integers have sum 1+2+3+4=10
, which exceeds 9
, so the answer is −1
.
*/
import java.util.*;
public class C {
    public static void solve(long n, long s) {
        long minSum =  n * (n+1)/2;

        if( s < minSum ) {
            System.out.println(-1);
            return;
        }

        if( n == 1 ) {
            System.out.println(s);
            return;
        }

        long x= (s - n * (n-1) / 2) /n;

        long total = (n+1) * x + n * (n+1) / 2;

        long remove = total - s;

        for( long i = x ; i <= x+n ; i++ ) {
            if( i != remove ) {
                System.out.print(i+" ");
            }
        }

        System.out.println();
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long s = sc.nextLong();

            solve(n, s);
        }

        sc.close();
    }
}
