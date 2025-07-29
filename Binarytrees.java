import com.sun.source.tree.Tree;

import java.util.*;
public class Binarytrees {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    static class BinaryTree{
        static int idx=-1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newnode = new Node(nodes[idx]);
            newnode.left=buildTree(nodes);
            newnode.right=buildTree(nodes);
            return newnode;
        }
    }
    public static void preorder(Node root){
        if(root== null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }
    public static void levelOrder(Node root){
        if(root==null){
            return;
        }
        Queue<Node> q =new LinkedList<>();
        q.add(root);
        q.add(null);
        while (!q.isEmpty()){
            Node currNode = q.remove();
            if(currNode == null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }
                else{
                    q.add(null);
                }
            }
            else{
                System.out.print(currNode.data+" ");
                if(currNode.left !=null){
                    q.add(currNode.left);
                }
                if(currNode.right != null){
                    q.add(currNode.right);
                }
            }
        }
    }
    public static int countofnodes(Node root){
        if(root==null){
            return 0;
        }
        int leftnodes=countofnodes(root.left);
        int rightnodes=countofnodes(root.right);

        return leftnodes+rightnodes+1;
    }
    public static int sumofnodes(Node root){
        if(root==null){
            return 0;
        }
        int leftsum=sumofnodes(root.left);
        int rightsum=sumofnodes(root.right);

        return leftsum+rightsum+root.data;
    }
    public static int height(Node root){
        if(root==null){
            return 0;
        }
        int leftheight=height(root.left);
        int rightheight=height(root.right);
        int myheight=Math.max(leftheight,rightheight)+1;
        return myheight;
    }
    public static int diameter(Node root){
        if(root==null){
            return 0;
        }
        int dia1=diameter(root.left);
        int dia2=diameter(root.right);
        int dia3=height(root.left)+height(root.right)+1;

        return Math.max(dia3,Math.max(dia1,dia2));
    }
    static class Treeinfo{
        int ht;
        int dia;
        Treeinfo(int ht,int dia){
            this.ht=ht;
            this.dia=dia;
        }
    }
    public static Treeinfo diameter2(Node root){
        if(root==null){
            return new Treeinfo(0,0);
        }
        Treeinfo left=diameter2(root.left);
        Treeinfo right=diameter2(root.right);
        int myHt= Math.max(left.ht,right.ht)+1;
        int dia1=left.dia;
        int dia2=right.dia;
        int dia3= left.ht+ right.ht+1;
        int myDia=Math.max(Math.max(dia1,dia2),dia3);
        Treeinfo myinfo =new Treeinfo(myHt,myDia);
        return myinfo;
    }
    public static void main(String[] args){
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println(root.data);
//        preorder(root);
//        inorder(root);
//        postorder(root);
//        levelOrder(root);
//        System.out.println(countofnodes(root));
//        System.out.println(sumofnodes(root));
//        System.out.println(height(root));
//        System.out.println(diameter(root));
        System.out.println(diameter2(root).dia);
    }

}
