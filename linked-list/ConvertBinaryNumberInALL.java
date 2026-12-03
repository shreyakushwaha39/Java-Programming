import java.util.*;
public class ConvertBinaryNumberInALL {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public int getDecimalValue(Node head) {
        int num=0;
        while(head!=null) {
            num=num*2+head.val;
            head=head.next;
        }
        return num;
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
        ConvertBinaryNumberInALL cbn=new ConvertBinaryNumberInALL();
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
        int decimalValue=cbn.getDecimalValue(head);
        System.out.println(decimalValue);
    }
}
