import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter; 

public class NumberSpiral {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine());
        PrintWriter pr = new PrintWriter(System.out);
        for(int i = 0; i < n; i++){
            String s = br.readLine();
            String[] arr = s.split(" ");
            long y = Long.parseLong(arr[0]);
            long x = Long.parseLong(arr[1]);

            if(x > y){
                long areaX = (x-1)*(x-1);
                long addX = 0;
                if(x % 2 == 0){
                    addX = y;
                }else{
                    addX = (2*x)-y;
                }
                pr.println(areaX+addX);
            }else{
                long areaY = (y-1)*(y-1);
                long addY = 0;
                if(y % 2 != 0){
                    addY = x;
                }else{
                    addY = (2*y)-x;
                }
                pr.println(addY+areaY);
            }
        }
        pr.flush();
    }
}
