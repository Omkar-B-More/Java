import java.util.Scanner;
public class Condition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number" );
        int x = sc.nextInt();
        if(x%2==0){
            System.out.println("Num is even");
        }else{
            System.out.println("Num is odd");
        }
    }

}
