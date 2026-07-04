public class firstneginwindow {
    public static void main(String[] args) {
        int[] arr={ 1,3,-1,-3,5,3,6,7};
        int k=3;
        int[] ans2=ans(arr, k);
        for (int i : ans2) {
            System.out.print(i+" ");
        }
    }
    public static int[] ans(int[] nums,int k){
        int[] arr=new int[nums.length-k+1];
        int max=nums[0];
        int count=0;
        for (int i=0;i<k;i++) {
            max=Integer.max(max, nums[i]);
        }
        arr[count++]=max;
        max=nums[0];
        for(int i=1;i<=nums.length-k;i++){
                max=nums[i];
            for(int j=i;j<=i+k-1;j++){
                max=Integer.max(max, nums[j]);
            }
            arr[count++]=max;
        }
        return arr;
    }
}
