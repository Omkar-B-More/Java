import java.util.*;
public class Bits {
    public static void main(String[] args){
        Scanner sc;
        sc = new Scanner(System.in);
        int oper = sc.nextInt();
        int n = 5;
        int pos = 1;
        int bitmask = 1<<pos;

        
        if(oper == 0){
            int notbitmask = ~(bitmask);
            int newnum = notbitmask & n;
            System.out.println(newnum);
        } else if (oper == 1) {
            int newnum = bitmask | n;
            System.out.println(newnum);
        }
        else{
            System.out.println("INVALID TERM");
        }
    }
}
