import java.io.*;
public class _02_Vanya_And_Fence {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] nh = br.readLine().split(" ");
        String[] h = br.readLine().split(" ");

        int w = Integer.parseInt(nh[0]);

        for( String ch : h ) {
            if( Integer.parseInt(ch) > Integer.parseInt(nh[1])) {
                w++;
            }
        }

        System.out.println(w);
    }
}
