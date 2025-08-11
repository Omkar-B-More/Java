//Q1 WORD BREAK PROBLEM
//Q2 START WITH PREFIX PROBLEM
//Q3 COUNT UNIQUE SUBSTRING
//Q4 LONGEST WORD WITH ALL PREFIXES

public class AdvanceTrieQ {
    static class Node {
        Node[] children;
        boolean eow;      //end of word

        public Node() {
            children = new Node[26];
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
            eow = false;
        }
    }

    static Node root = new Node();

    public static void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            if (i == word.length() - 1) {
                curr.children[idx].eow = true;
            }
            curr = curr.children[idx];
        }
    }

    public static boolean search(String key) {
        Node curr = root;
        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';
            Node node = curr.children[idx];
            if (node == null) {
                return false;
            }
            if (i == key.length() - 1 && node.eow == false) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    public static boolean wordbreak(String key) {
        if (key.length() == 0) {
            return true;
        }
        for (int i = 1; i <= key.length(); i++) {
            String firstPart = key.substring(0, 1);
            String secPart = key.substring(i);
            if (search(firstPart) && wordbreak(secPart)) {
                return true;
            }
        }
        return false;
    }

    public static boolean startwith(String prefix) {
        Node curr = root;
        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }
    public static int countNode(Node root){
        if(root==null){
            return 0;
        }
        int count =0;
        for(int i=0;i<25;i++){
            if(root.children[i]!=null){
                count+=countNode(root.children[i]);
            }
        }
        return count+1;
    }
    public static String ans="";
    public static void longestWord(Node root ,StringBuilder temp){
        if(root==null){
            return;
        }
        for(int i=0;i<26;i++){
            if(root.children[i]!=null && root.children[i].eow==true){
                temp.append((char)(i+'a'));
                if(temp.length()>ans.length()){
                   ans=temp.toString();
                }
                longestWord(root.children[i],temp);
                temp.deleteCharAt(temp.length()-1);
            }
        }
    }

    public static void main(String[] args) {
//        String words[]={"i","like","sam","samsung","mobile"};                                         //For question 1
//       String key="ilikesam";
//       for(int i=0;i< words.length;i++){
//           insert(words[i]);
//       }
//        System.out.println(wordbreak(key));                                                           //For question 1
//        String words[] = {"apple","app","mango","man","women"};                                       //For question 2
//        String prefix = "app";
//        for (int i = 0; i < words.length; i++) {
//            insert(words[i]);
//        }
//        System.out.println(startwith(prefix));                                                        //For question 2
//          String str="ababa";                                                                         //For question 3
//          for(int i=0;i<str.length();i++){
//              String suffix=str.substring(i);
//              insert(suffix);
//          }
//        System.out.println(countNode(root));                                                          //For question 3
//         String words[]={"a","banana","app","appl","ap","apply","apple"};                             //For question 4
//         for(int i=0;i<words.length;i++){
//             insert(words[i]);
//         }
//         longestWord(root,new StringBuilder(" "));
//         System.out.println(ans);                                                                     //For question 4
    }

}


