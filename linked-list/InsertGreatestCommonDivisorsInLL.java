import java.util.*;
public class InsertGreatestCommonDivisorsInLL {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public Node insertGreatestCommonDivisors(Node head) {
        if(head==null || head.next==null) {
            return head;
        }
        Node curr=head;
        while(curr.next!=null) {
            int gcd=gcd(curr.val,curr.next.val);
            Node newNode=new Node(gcd);
            newNode.next=curr.next;
            curr.next=newNode;
            curr=curr.next.next;
        }
        return head;
    }

    private int gcd(int a, int b) {
        if(b==0) {
            return a;
        }
        return gcd(b,a%b);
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
        InsertGreatestCommonDivisorsInLL igcdll=new InsertGreatestCommonDivisorsInLL();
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
        head=igcdll.insertGreatestCommonDivisors(head);
        igcdll.printList(head);
    }
}
