import java.util.*;
public class DeleteNodeInALinkedList {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public void deleteNode(Node node) {
        if(node==null || node.next==null) {
            return;
        }
        node.val=node.next.val;
        node.next=node.next.next;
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
        DeleteNodeInALinkedList dl=new DeleteNodeInALinkedList();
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
        dl.printList(head);
        int deletevalue=sc.nextInt();
        Node curr=head;
        while(curr!=null) {
            if(curr.val==deletevalue) {
                dl.deleteNode(curr);
                break;
            }
            curr=curr.next;
        }
        dl.printList(head);
    }
}
