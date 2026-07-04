
// NEED RECURSION;
// LINKED LIST
//TREE IS LIKE MULTI BRANCHED LINKED LIST





import java.util.*;
public class basic {
        static int count=0;
        static int sum=0;
        static int mult=1;

    
    static class node{
        int val;
        node left;
        node right;
        node(int val){
            this.val=val;
        }
    }

    public static void main(String[] args) {
        node a=new node(-1);
        node b=new node(-2);
        node c=new node(-3);
        node d=new node(-4);
        node e=new node(5);
        node f=new node(-6);
        node g=new node(700);
        a.left=b; a.right=c;

        b.left=d; b.right=e;

        c.left=f; c.right=g;


        display(a);
        System.out.println();
        System.out.println("size by count variable "+count);
        int size2=size(a);
        System.out.println("size by recursion "+size2);

        System.out.println("the sum is "+ add(a));

        System.out.println("the product is "+product(a));

        System.out.println("product of non negative value in tree is "+productnonneg(a));

        System.out.println("maximum element in tree is "+ maximum(a));

        System.out.println("THe level of tree is" + levels(a));
        
    }
    public static void display(node root){
        if(root==null) return ;
        count++;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }

    public static int size(node root){
        if (root==null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    public static int add(node root){
        if(root==null) return 0;
        sum+=root.val;
        add(root.left);
        add(root.right);
        return sum;


        // OR
        // if(root==null) return 0;
        // return root.val+sum(root.left)+sum(root.right);
    }

    public static int product(node root){
        if(root==null) return 1;
        return root.val*product(root.left)*product(root.right);
    }
    
    public static int productnonneg(node root){
        if(root==null)return 1;
        if(root.val>=0) mult*=root.val;
        productnonneg(root.left);
        productnonneg(root.right);
        return mult;
    }
    public static int maximum(node root){
        if(root==null) return Integer.MIN_VALUE;
        return Math.max(root.val,Math.max(maximum(root.left),maximum(root.right)));
    }

    public static int levels(node root){
        if(root==null) return 0;
        return 1+ Math.max(levels(root.left), levels(root.right));
    }
}