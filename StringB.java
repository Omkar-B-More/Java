public class StringB {
    public static void main(String[] args){
        StringBuilder sb =new StringBuilder("Tony");
//        System.out.println(sb);

//        System.out.println(sb.charAt(2));

//        sb.setCharAt(0,'p');
//        System.out.println(sb);

//        sb.insert(0,"S");
//        System.out.println(sb);
//
//        sb.delete(0,1);
//        System.out.println(sb);
//
//        sb.append("S");
//        System.out.println(sb);

//        sb.reverse();
//        System.out.println(sb);

        for(int i=0;i<sb.length()/2;i++){
            int front = i;
            int back = sb.length() -1-i;

            char frontchar = sb.charAt(front);
            char backchar = sb.charAt(back);

            sb.setCharAt(front,backchar);
            sb.setCharAt(back,frontchar);
        }
        System.out.println(sb);
    }
}
