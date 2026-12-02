import java.util.*;
public class PartitionList {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public Node partition(Node head, int x) {
        if(head==null || head.next==null) {
            return head;
        }
        Node small=new Node(0);
        Node large=new Node(0);
        Node s=small;
        Node l=large;
        while(head!=null) {
            if(head.val<x) {
                s.next=head;
                s=s.next;
            }
            else{
                l.next=head;
                l=l.next;
            }
            head=head.next;
        }
        l.next=null;
        s.next=large.next;
        return small.next;
    }

    public void printList(Node head) {
        Node curr=head;
        while(curr!=null) {
            System.out.print(curr.val+" ");
            curr=curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        PartitionList pl=new PartitionList();
        int n=sc.nextInt();
        Node head=null;
        Node temp=head;
        for(int i=0;i<n;i++) {
            int val=sc.nextInt();
            Node newNode=new Node(val);
            if(head==null) {
                head=newNode;
                temp=newNode;
            }
            else{
                temp.next=newNode;
                temp=newNode;
            }
        }
        int x=sc.nextInt();
        head=pl.partition(head,x);
        pl.printList(head);
    }
}
