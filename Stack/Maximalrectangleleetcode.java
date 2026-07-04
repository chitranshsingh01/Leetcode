  import java.util.Stack;
public class Maximalrectangleleetcode {

  


        public static int largestRectangleArea(int[] heights){

            Stack<Integer> st=new Stack<>();
            int n=heights.length;
            int[] nse=new int[n];
            int[] pse=new int[n];
            st.push(n-1);
            nse[n-1]=n;
            for(int i=n-2;i>=0;i--){
                while(st.size()>0 && heights[st.peek()]>=heights[i]) st.pop();
                if(st.size()==0) nse[i]=n;
                else nse[i]=st.peek();
                st.push(i);
            }
            while(st.size()>0) st.pop();
            pse[0]=-1;
            st.push(0);
            for(int i=1;i<=n-1;i++){
                while(st.size()>0 && heights[st.peek()]>=heights[i]) st.pop();
                if(st.size()==0) pse[i]=-1;
                else pse[i]=st.peek(); 
                st.push(i);
            }
            int maxarea=0;
            for (int i = 0; i < n; i++) {
                int area=heights[i]*(nse[i]-pse[i]-1);
                maxarea=Integer.max(maxarea, area);
            }
            return maxarea;
        }
    public static void main(String[] args) {
        int[][] matrix={{1,0,1,0,0},
                        {1,0,1,1,1}, 
                        {1,1,1,1,1},
                        {1,0,0,1,0}};

                   int ans = maximalRectangle(matrix);
                   System.out.println(ans);
    }

      public static int maximalRectangle(int[][] matrix) {
        int maxarea=0;

         for (int i = 1; i <matrix.length; i++) {
        for (int j = 0; j < matrix[0].length; j++) {
            if(matrix[i][j]==1){
                matrix[i][j]+=matrix[i-1][j];
            }
        }
     }

     int[] arr=new int[matrix[0].length];
     for (int i = matrix.length-1; i>=0; i--) {
        for (int j = 0; j <matrix[0].length; j++) {
            arr[j]=matrix[i][j];
        }
        int area=largestRectangleArea(arr);
        maxarea=Integer.max(maxarea, area); 
     }
        return maxarea;
        
    }
    
}

