import java.util.Scanner;

public class WierdAlogrithm {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();
        while(num != 1){
            System.out.print(num+" ");
            if((num & 1) == 0){
                num = num / 2;
            }else {
                num = 3 * num + 1;
            }
        }
        System.out.print(1);
    }
}