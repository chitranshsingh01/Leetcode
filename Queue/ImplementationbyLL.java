import java.util.*;
 class node{
        int val;
        node next;
        node(int val){
            this.val=val;
            this.next=null;
        }
    }
     class QueueLL{
        node head;
        node tail;
        int size=0;

        public void add(int val){
            node temp=new node(val);     
            if(size==0){
                head=tail=temp;
            }
            else{
                tail.next=temp;
                tail =temp;
            }
            size++;
        }
        public int remove(){
            int ans;
            if(head==null) return -1;
            else{
                ans=head.val;
                head=head.next;
            }
             if (head == null) { 
                 tail = null;
             }
            size--;
            return ans;

        }
        public void display(){
            node temp=head;
            if(head==null) {
                System.out.println("queue is empty") ;
                return ;
            }
            for (int i = 0; i <size; i++) {
                System.out.print(temp.val+" ");
                temp=temp.next;
            } 
            System.out.println();
        }
        public int peek(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            return head.val;
        }
    }
public class ImplementationbyLL {
    public static void main(String[] args) {
        QueueLL a=new QueueLL();
        a.add(10);
        a.add(20);
        a.add(30); 
         a.display();
        a.add(40);  
        a.add(50); 
        a.display();
       System.out.println( a.peek());
        a.remove();
        a.display();  
        a.remove();
        a.remove();
        a.display();
    }

    
}
