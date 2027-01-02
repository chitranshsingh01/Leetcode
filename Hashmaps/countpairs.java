import java.util.HashMap;

public class countpairs {
    public static void main(String[] args) {
        String st="aabb"; // op - 5 
        System.out.println(count(st));
        
    }
    
    public static int count(String s){

        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }
        int ans=0;
        for(int num:map.values()){
            ans+= num*num;
        }
        return ans;
    }
}
