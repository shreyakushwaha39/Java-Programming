import java.util.*;
public class DeleteNodesFromLinkedListPresentInArray {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public Node deleteNodes(Node head, int[] arr) {
        if(head==null || head.next==null) {
            return head;
        }
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<arr.length;i++) {
            set.add(arr[i]);
        }
        Node dummy=new Node(0);
        dummy.next=head;
        Node curr=dummy;
        while(curr.next!=null) {
            if(set.contains(curr.next.val)) {
                curr.next=curr.next.next;
            }
            else{
                curr=curr.next;
            }
        }
        return dummy.next;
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
        DeleteNodesFromLinkedListPresentInArray dl=new DeleteNodesFromLinkedListPresentInArray();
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
        int m=sc.nextInt();
        int[] arr=new int[m];
        for(int i=0;i<m;i++) {
            arr[i]=sc.nextInt();
        }
        head=dl.deleteNodes(head,arr);
        dl.printList(head);
    }
}

