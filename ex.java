public class ex{
    public static void main(String[] args) {
        // System.out.println("hello world");
        // System.out.println(4==5);
        //  int a=128;
        // int b=128;
        int[] nums={1,2,3,4,5,7,8,9};
        int n=nums.length-1;
        int i=0;
        helper(nums,i,n);

        // System.out.println(a==b);
    }
    public static void helper(int[] nums,int i,int n){
        if(i>=n){
            return;
        }
        helper(nums,i+1,n-1);
        System.out.println(nums[i]+" "+nums[n]+" ");

        
    }
}