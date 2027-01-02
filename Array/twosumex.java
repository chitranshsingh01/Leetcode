import java.util.ArrayList;

public class twosumex{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8};
        int ans=10;
        ArrayList<Integer> arr2=new ArrayList<>();
        arr2.add(10);
        arr2.add(10);
        arr2.add(10);
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i]+arr[j]==ans){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
    }
}