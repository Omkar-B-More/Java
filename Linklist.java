public class Linklist {
    node head;
    private int size;

    Linklist(){
        this.size=0;
    }

    class node{
        String data;
        node next;

        node(String data){
            this.data=data;
            this.next=null;
            size++;
        }
    }

//    add-first,last
    public void addfirst(String data){
       node newnode= new node(data);
       if(head == null){
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }

    public void addlast(String data){
        node newnode= new node(data);

        if(head == null){
            head=newnode;
            return;
        }
        node currNode=head;

        while(currNode.next != null){
            currNode=currNode.next;
        }
        currNode.next=newnode;
    }

    public void printList(){
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        node currNode=head;
        while(currNode != null){
            System.out.print(currNode.data+" --> ");
            currNode=currNode.next;
        }
        System.out.println("NULL");
    }

//    delete first
    public void deletefirst(){
        if(head==null){
            System.out.println("The list is empty");
            return;
        }
        size--;
        head=head.next;
    }

//    delete last
    public void deletelast(){
        if(head==null){
            System.out.println("The list is empty");
            return;
        }
        size--;

        if (head.next == null) {
            head=null;
            return;
        }
        node secondlast = head;
        node lastnode=head.next;
        while(lastnode.next!=null){
            lastnode=lastnode.next;
            secondlast = secondlast.next;
        }
        secondlast.next=null;
    }

    public int getsize(){
        return size;
    }

    public void reverseIterate(){
        if(head==null || head.next==null){
            return;
        }

        node prevNode=head;
        node currNode=head.next;
        while(currNode!=null){
            node nextNode = currNode.next;
            currNode.next=prevNode;

//            update
            prevNode=currNode;
            currNode=nextNode;
        }
        head.next=null;
        head=prevNode;
    }
    public node reverserecursive(node head){
        if(head==null ||head.next==null){
            return head;
        }

        node newhead=reverserecursive(head.next);
        head.next.next=head;
        head.next=null;

        return newhead;
    }
    public static void main(String[] args){
        Linklist list =new Linklist();
//        list.addfirst("a");
//        list.addfirst("is");
//        list.printList();
//        list.addlast("list");
//        list.printList();
//        list.addfirst("this");
//        list.printList();
//        list.deletefirst();
//        list.printList();
//        list.deletelast();
//        list.printList();
//        System.out.println(list.getsize());
//        list.addfirst("this");
//        list.printList();
//        System.out.println(list.getsize());
        list.addlast("a");
        list.addlast("b");
        list.addlast("c");
        list.addlast("d");
        list.printList();
        list.head=list.reverserecursive(list.head);
        list.printList();
    }
}
