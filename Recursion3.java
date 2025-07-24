import java.util.ArrayList;
public class Recursion3 {
    public static void printsubset(ArrayList<Integer> Subset){
        for(int i=-0;i<Subset.size();i++){
            System.out.print(Subset.get(i)+" ");
        }
        System.out.println();
    }
    public static void Finesubset(int n,ArrayList<Integer> Subset){
        if (n==0){
            printsubset(Subset);
            return;
        }
        Subset.add(n);
        Finesubset(n-1,Subset);
        Subset.remove(Subset.size()-1);
        Finesubset(n-1,Subset);

    }
    public static void main(String[] args){
       int n=3;
       ArrayList<Integer> Subset=new ArrayList<>();
       Finesubset(n,Subset);
    }
}
