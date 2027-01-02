import java.util.HashMap;

public class anagram {
    public static void main(String[] args) {
        
    }
      public static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            char b=t.charAt(i);
            map.put(a,map.getOrDefault(a,0)+1);
            map.put(b,map.getOrDefault(b,0)+1);
        }
        for(char ch:map.keySet()){
            int num=map.get(ch);
            if(num%2!=0) return false;
        }
        return true;
    }
    
}
