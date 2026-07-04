public class L506 {
    public static void main(String[] args) {
        int[] arr={1,2,3,5,7,4,6,3,3};
        int k=10;
        int ans=subarraySum(arr,k);
        System.out.print(ans);
        
    }

      public static int subarraySum(int[] nums, int k) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            int sum=0; 
            for(int j=i;j<nums.length;j++){
                sum=sum+nums[j];
                if(sum==k) count++;
            }
        }
        return count;
    }
    
}
