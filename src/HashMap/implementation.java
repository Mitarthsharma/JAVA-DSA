package HashMap;
import java.util.*;
public class implementation {
    public static void main(String[] args) {
        HashMap<String,Integer> map=new HashMap<>();
        map.put("mitarth",100);
        map.put("sharma",200);
        map.put("yahishit",100);
        int a=map.getOrDefault("mitarth",0);
        map.remove("sharma");
        boolean b=map.containsKey("sharma");

        System.out.println(a);
        System.out.println(b);

    }


}
