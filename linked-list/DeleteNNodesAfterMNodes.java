public class DeleteNNodesAfterMNodes {
    static class Node {
        int val;
        Node next;
        Node(int val) {
            this.val=val;
            this.next=null;
        }
    }

    public Node deleteNAfterM(Node head, int M, int N) {
        if(head==null || head.next==null) {
            return head;
        }
        Node curr=head;
        while(curr!=null) {
            for(int i=1;i<M && curr!=null;i++) {
                curr=curr.next;
            }
            if(curr==null) {
                break;
            }
            Node temp=curr.next;
            for(int i=1;i<=N && temp!=null;i++) {
                temp=temp.next;
            }
            curr.next=temp;
            curr=temp;
        }
        return head;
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
        DeleteNNodesAfterMNodes dl=new DeleteNNodesAfterMNodes();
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
        int M=sc.nextInt();
        int N=sc.nextInt();
        head=dl.deleteNAfterM(head,M,N);
        dl.printList(head);
    }
}
