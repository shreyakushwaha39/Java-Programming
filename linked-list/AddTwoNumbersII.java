import java.util.*;
public class AddTwoNumbersII {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public Node addtwoNumbers(Node l1, Node l2) {
        l1=reverse(l1);
        l2=reverse(l2);
        Node dummy=new Node(0);
        Node curr=dummy;
        int carry=0;
        while(l1!=null || l2!=null || carry!=0) {
            int sum=carry;
            if(l1!=null) {
                sum+=l1.val;
                l1=l1.next;
            }
            if(l2!=null) {
                sum+=l2.val;
                l2=l2.next;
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
        AddTwoNumbersII atn=new AddTwoNumbersII();
        int n1=sc.nextInt();
        Node l1=null;
        Node temp1=l1;
        for(int i=0;i<n1;i++) {
            int val=sc.nextInt();
            Node newNode=new Node(val);
            if(l1==null) {
                l1=newNode;
                temp1=newNode;
            }
            else{
                temp1.next=newNode;
                temp1=newNode;
            }
        }
        int n2=sc.nextInt();
        Node l2=null;
        Node temp2=l2;
        for(int i=0;i<n2;i++) {
            int val=sc.nextInt();
            Node newNode=new Node(val);
            if(l2==null) {
                l2=newNode;
                temp2=newNode;
            }
            else{
                temp2.next=newNode;
                temp2=newNode;
            }
        }
        Node result=atn.addtwoNumbers(l1,l2);
        atn.printList(result);
    }
}