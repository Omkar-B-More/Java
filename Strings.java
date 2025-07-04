import java.lang.invoke.LambdaMetafactory;

public class Strings {
    public static void main(String[] args){
//        String Fname = "Tony";
//        String Lname = "Stark";
//        String Fullname = Fname +" "+ Lname;
//        System.out.println(Fullname.length());
//        for(int i =0;i<Fullname.length();i++){
//            System.out.println(Fullname.charAt(i));
//        }


//        String name1="ba";
//        String name2="b";
//        if(name1.compareTo(name2)==0){
//            System.out.println("String are equal");
//        }
//        else{
//            System.out.println("String are not equal");
//        }

        String sentence ="Tonystark";
        String name =(sentence.substring(0,4));
        System.out.println(name);
    }
}
