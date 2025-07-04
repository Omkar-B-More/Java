import java.util.*;
public class Function {
    public static int primeFact(int n){
        int fact =1;
        for(int i=n;i>=1;i--){
            fact=fact*i;
        }
        return fact;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        int n2 = sc.nextInt();

        System.out.println(primeFact(n));
    }
}
