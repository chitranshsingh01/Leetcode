import java.util.*;
public class L1796{
    public static void main(String[] args) {
        String s="ck0717";
        System.out.println(secondHighest(s));
    }
    public static int secondHighest(String s) {
        ArrayList<Integer> arr=new ArrayList<>();
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int a=ch-'0';
                set.add(a);
            }
        }
        for(int i :set) arr.add(i);
        Collections.sort(arr, Collections.reverseOrder());
        if(arr.size()>=2) return arr.get(1);
        else return -1;
    }
}