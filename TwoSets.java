import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class TwoSets {
    
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pr = new PrintWriter(System.out);
        long n = Long.parseLong(br.readLine());

        long sum = (n*(n+1))/2;
        if(sum % 2 != 0){
            pr.println("NO");
        }else{
            pr.println("YES");
            long target = sum / 2;
            long curr = n;
            long count = 0;
            StringBuilder set1 = new StringBuilder();
            StringBuilder set2 = new StringBuilder();
            while(target > 0){
                if(target - curr >= 0){
                    target -= curr;
                    set1.append(curr + " ");
                    count++;
                }else{
                    set2.append(curr + " ");
                }
                curr--;
            }
            pr.println(count);
            pr.println(set1.toString());
            pr.println(n-count);
            while(curr > 0){
                set2.append(curr + " ");
                curr--;
            }
            pr.println(set2.toString());
        }
        pr.close();
    }
}
