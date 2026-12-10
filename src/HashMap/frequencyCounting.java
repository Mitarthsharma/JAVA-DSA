package HashMap;
import java.util.*;
public class frequencyCounting {
    public static void main(String[] args) {
        int[] arr={1,2,2,1,3,4,3,1};

        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
           map.put(num,map.getOrDefault(num,0)+1);
        }
        System.out.println(map);
    }
}
