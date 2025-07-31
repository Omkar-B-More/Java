import java.util.HashSet;
import java.util.Iterator;
public class Hashsets {

    public static void main(String[] args){
        HashSet<Integer> set= new HashSet<>();
//        Insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);
//        Search-contain
//        if(set.contains(1)){
//            System.out.println("sets contain 1");
//        }
//        if(set.contains(6)){
//            System.out.println("set doesmot contain 6");
//        }
//      delete
//        set.remove(1);
//        if(!set.contains(1)){
//            System.out.println("we deleted 1");
//        }
//        Size of array
        System.out.println("size of array is "+set.size());
        System.out.println(set);
//        Iterator
        Iterator it = set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

    }
}
