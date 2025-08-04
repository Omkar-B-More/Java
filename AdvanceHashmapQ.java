import java.io.FilterOutputStream;
import java.util.HashMap;
import java.util.HashSet;

public class AdvanceHashmapQ {
    //    Q1.FIND THE MAJORITY ELEMENT(MOST REPEATED NUMBER) IN THE ARRAY
//    public static void majorityElement(int num[]){
//        HashMap<Integer,Integer> map =new HashMap<>();
//        int n=num.length;
//        for (int i=0;i<n;i++){
//            if(map.containsKey(num[i])){
//                map.put(num[i],map.get(num[i])+1);
//            }
//            else{
//                map.put(num[i],1);
//            }
//        }
//            for(int key:map.keySet()){
//                if(map.get(key)>n/3){
//                    System.out.println(key);
//                }
//            }
//    }
//    Q2 UNION OF 2 ARRAYS
//    public static int union(int arr1[],int arr2[]){
//        HashSet<Integer> set=new HashSet<>();
//        for(int i=0;i<arr1.length;i++){
//            set.add(arr1[i]);
//        }for(int j=0;j<arr2.length;j++){
//            set.add(arr2[j]);
//        }
//        return set.size();
//    }
//    Q3 INTERSECTION OF 2 ARRAYS
//    public static int intersection(int arr1[], int arr2[]) {
//        HashSet<Integer> set=new HashSet<>();
//        int count=0;
//        for(int i=0;i<arr1.length;i++){
//            set.add(arr1[i]);
//        }for(int j=0;j<arr2.length;j++){
//            if(set.contains(arr2[j])){
//                count++;
//                set.remove(arr2[j]);
//            }
//        }
//        return count;
//    }
//    Q4 FIND ITINERARY(PATH) FROM TICKETS
//    public static String getStart(HashMap<String,String> tick){
//        HashMap<String,String> revMap=new HashMap<>();
//        for(String key:tick.keySet()){
//            revMap.put(tick.get(key),key);
//        }
//        for(String key:tick.keySet()){
//            if(!revMap.containsKey(key)){
//                return key;
//            }
//        }
//        return null;
//    }
//      Q5 SUBARRAY SUM EQUAL TO K

    public static void main(String[] args) {
//        int nums[]={1,3,2,5,1,3,1,5,1};                                                            /* FOR QUESTION 1*/
//        majorityElement(nums);                                                                     /* FOR QUESTION 1*/
//          int arr1[]={7,3,9};                                                                      /* FOR QUESTION 2*/
//          int arr2[]={6,3,9,2,9,4};                                                                /* FOR QUESTION 2*/
//        System.out.println(union(arr1,arr2));                                                      /* FOR QUESTION 2*/
//        int arr1[] = {7, 3, 9};                                                                    /* FOR QUESTION 3*/
//        int arr2[] = {6, 3, 9, 2, 9, 4};                                                           /* FOR QUESTION 3*/
//        System.out.println(intersection(arr1,arr2));                                               /* FOR QUESTION 3*/
//        HashMap<String,String>tickets=new HashMap<>();                                             /* FOR QUESTION 4*/
//        tickets.put("Chennai","Bengaluru");                                                        /* FOR QUESTION 4*/
//        tickets.put("Mumbai","Delhi");                                                             /* FOR QUESTION 4*/
//        tickets.put("Goa","Chennai");                                                              /* FOR QUESTION 4*/
//        tickets.put("Delhi","Goa");                                                                /* FOR QUESTION 4*/
//        String start=getStart(tickets);                                                            /* FOR QUESTION 4*/
//        while (tickets.containsKey(start)){                                                        /* FOR QUESTION 4*/
//            System.out.print(start+"->");                                                          /* FOR QUESTION 4*/
//            start=tickets.get(start);                                                              /* FOR QUESTION 4*/
//        }                                                                                          /* FOR QUESTION 4*/
//        System.out.println(start);                                                                 /* FOR QUESTION 4*/
//        int arr[]={10,2,-2,-20,10};                                                                /* FOR QUESTION 5*/
//        int k=-10;                                                                                 /* FOR QUESTION 5*/
//        HashMap<Integer,Integer> map=new HashMap<>();                                              /* FOR QUESTION 5*/
//        map.put(0,1);                                                                              /* FOR QUESTION 5*/
//        int ans=0;                                                                                 /* FOR QUESTION 5*/
//        int sum =0;                                                                                /* FOR QUESTION 5*/
//        for(int j=0;j<arr.length;j++){                                                             /* FOR QUESTION 5*/
//            sum+=arr[j];                                                                           /* FOR QUESTION 5*/
//            if(map.containsKey(sum-k)){                                                            /* FOR QUESTION 5*/
//                ans+=map.get(sum-k);                                                               /* FOR QUESTION 5*/
//            }                                                                                      /* FOR QUESTION 5*/
//            if(map.containsKey(sum)){                                                              /* FOR QUESTION 5*/
//                map.put(sum,map.get(sum)+1);                                                       /* FOR QUESTION 5*/
//            }                                                                                      /* FOR QUESTION 5*/
//            else{                                                                                  /* FOR QUESTION 5*/
//                map.put(sum,1);                                                                    /* FOR QUESTION 5*/
//            }                                                                                      /* FOR QUESTION 5*/
//        }                                                                                          /* FOR QUESTION 5*/
//        System.out.println(ans);                                                                   /* FOR QUESTION 5*/
    }
}