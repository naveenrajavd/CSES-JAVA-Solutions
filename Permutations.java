import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Permutations {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);

        int n = Integer.parseInt(br.readLine());
        if(n == 3 || n == 2){
            out.println("NO SOLUTION");
        }else{
            StringBuilder sb = new StringBuilder();
            for(int i = 2; i <= n; i+=2){
            sb.append(i).append(" ");
            }
            for(int i = 1; i <= n; i+=2){
                sb.append(i).append(" ");
            }
            out.println(sb.toString().trim());
        }
        out.flush();
    }

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     if(n == 3 || n == 2){
    //         System.out.println("NO SOLUTION");
    //         return;
    //     }
    //     for(int i = 2; i <= n; i+=2){
    //         System.out.print(i+" ");
    //     }
    //     for(int i = 1; i <= n; i+=2){
    //         System.out.print(i+" ");
    //     }
    //     sc.close();
    // }
}
