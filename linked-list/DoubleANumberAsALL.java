import java.util.*;
public class DoubleANumberAsALL {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public Node doubleNumber(Node head) {
        if(head==null) {
            return null;
        }
        head=reverse(head);
        Node dummy=new Node(0);
        Node curr=dummy;
        int carry=0;
        while(head!=null || carry!=0) {
            int sum=carry;
            if(head!=null) {
                sum+=head.val*2;
                head=head.next;
            }
            carry=sum/10;
            curr.next=new Node(sum%10);
            curr=curr.next;
        }
        return reverse(dummy.next);
    }

    public Node reverse(Node head) {
        Node prev=null;
        Node curr=head;
        while(curr!=null) {
            Node nextNode=curr.next;
            curr.next=prev;
            prev=curr;
            curr=nextNode;
        }
        return prev;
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
        DoubleANumberAsALL dan=new DoubleANumberAsALL();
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
        Node doubledList=dan.doubleNumber(head);
        dan.printList(doubledList);
    }
}
