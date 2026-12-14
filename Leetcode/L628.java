import java.util.*;
public class L628{
    public static void main(String[] args) {
        
        int[] arr={-1,-2,1,2,3};  // -2,-1,1,2,3    = 6
        int[] arr2={1,2,3};
        int ans=maximumProduct(arr);
        System.out.println(ans);

        
    }
//      public static int maximumProduct(int[] nums) {
//         Arrays.sort(nums);
//         int i=0;
//         int j=nums.length-1;
//         int mult=1;
//         boolean flag=false;
//         if(nums[i]<0 && nums[j]<0){
//             for(int a=0;a<3;a++){
//                 mult*=nums[j];
//                 j--;
//             }
//             return mult;
//         }
//         for(int k=0;k<3;k++){
        
//             if(nums[i]*-1>nums[j]){
//                 if(i==2) {
//                     flag=true;
//                     break;

//                 }
//                 mult=mult*nums[i];
//                 i++;
//             }
//             else{
//                 mult=mult*nums[j];
//                 j--;
//             }
//         }
//         if(flag){
//             mult*=nums[j];
//         }
//         return mult;
        
//     }
// }

 public static int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length-1;
        int largest=nums[n];
        int seclargest=nums[n-1];
        int thirdlargest=nums[n-2];
        int smallest=nums[0];
        int secsmallest=nums[1];

        int max=largest*seclargest*thirdlargest;
        int secmax=smallest*secsmallest*largest;

        return Math.max(max,secmax);
       
    }
}
