import java.util.*;

public class first{
    public static void main(String[] args) {
        HashMap<String,Integer> map=new HashMap<>();
        map.put("akash",22);
        map.put("mahek",23);
        map.put("kshitij",24);
        System.out.println(map);
        System.out.println(map.get("akash"));
        System.out.println(map.get("kshitij"));
        map.remove("mahek");
        System.out.println(map);
        map.size();
        System.out.println(map.containsKey("akash"));
        System.out.println(map.containsValue("22"));

    }
}