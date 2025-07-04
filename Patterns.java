public class Patterns {
    public static void main(String[] Args){
    int m = 4;
//    int n = 1;
        for(int i = 1;i<=m;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j= 1;j<=2*(m-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i = m;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j= 1;j<=2*(m-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            System.out.println();
        }
    }
}




