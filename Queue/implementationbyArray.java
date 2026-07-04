public class implementationbyArray {

    static class circularqueue{
        int[] arr;
        int r;
        int f;
        int size;
        circularqueue(int capacity){
            arr= new int[capacity];
             
        }
        void add(int val){
            if(size==arr.length){
                System.out.println("queue is full");
                return;
            }
            arr[r++]=val; 
            if(r==arr.length) r=0;
            size++;  
        }
        
        int remove(){
            if(size==0){
                System.out.println("queue is empty");
                return -1;
            }
            int ans=arr[f];
            f++;
            size--;
            if(f==arr.length) f=0;
            return ans;
        }

        void display(){ 
            if(size==0) return;
             if(r<=f){ 
                for (int i= f; i< arr.length; i++) { 
                    System.out.print(arr[i]+" ");
                 } 
                 for (int i = 0; i <r; i++) { 
                    System.out.print(arr[i]+" ");
                 }
                }
                 else{
                     for (int i = f; i <r; i++) { 
                        System.out.print(arr[i]+" ");
                     }
                     } 
                      System.out.println();
                    }

                    int peek(){
                        if(size==0) return -1;
                        return arr[f];
                    }
    }
    public static void main(String[] args) {

        circularqueue q=new circularqueue(5);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.display();
        q.remove();
        q.remove();
        q.display();
        q.add(8);
        q.add(9);
        q.display(); 
        System.out.println("peek is "+q.peek()); 
    }
}
