import java.util.*;
public class mostfreqchar {
    public static void main(String[] args) {
        HashMap<Character,Integer> map=new HashMap<>();
        String st="gefydbwf";
        for(int i=0;i<st.length();i++){
            char ch=st.charAt(i);
            if(map.containsKey(ch)){
                int freq=map.get(ch);
                map.put(ch,freq+1);
            }else{
                map.put(ch,1);
            }
        }
        
        
    }
    
}
