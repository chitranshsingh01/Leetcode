public class withoutrepeating {
    public static void main(String[] args) {
        String st="qwertyuiop";
        System.out.println(fun(st));
    }
    public static int fun(String s){
        int j=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            for(int k=j;k<i;k++){
                if(s.charAt(i)==s.charAt(k)){
                    j=k+1;
                }
            }
            max=Math.max(max,i-j+1);
        }
        return max;
    }
}
