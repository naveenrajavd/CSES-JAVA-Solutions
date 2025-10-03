import java.util.Scanner;

public class Repetitions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int len = 0; char cur = s.charAt(0);
        int max = -1; int i = 0;
        while(i < s.length()){
            if(s.charAt(i) == cur){
                len++;
                i++;
            }else{
                max = Math.max(len,max);
                cur = s.charAt(i);
                len = 0;
            }
        }
        max = Math.max(len,max);
        System.out.println(max);
    }
}
