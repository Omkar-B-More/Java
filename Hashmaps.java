import java.util.*;

public class Hashmaps {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
//        Insertion
        map.put("India", 120);
        map.put("China", 150);
        map.put("Usa", 30);
//        System.out.println(map);
//
//        map.put("China", 180);
//        System.out.println(map);
//
////        Search
//        if (map.containsKey("China")) {
//            System.out.println("Key is present in the map");
//        } else {
//            System.out.println("Key is not present");
//        }
//        System.out.println(map.get("China"));
//        System.out.println(map.get("Indonesia"));

//        Itteration for print all element in maps
//        1st way
//       for(Map.Entry<String,Integer> e:map.entrySet()){
//           System.out.print(e.getKey());
//           System.out.println(e.getValue());
//       }
//        2nd way
//       Set<String> keys=map.keySet();
//       for(String key: keys){
//           System.out.println(key+" "+map.get(key));
//       }
        map.remove("China");
        System.out.println(map);
    }
}
