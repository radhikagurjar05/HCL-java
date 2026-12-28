
import java.util.*;
public class Day4MapS {
    public static void main(String args[]){
        Map<String, Integer> map = new HashMap<>();
        map.put("apple", 5);
        map.put("banana", 10);
         map.put("item", 10);
         System.out.println(map);
        System.out.println(map.get("apple"));
        System.out.println(map.containsKey("banana"));
        System.out.println(map.getOrDefault("apple", 5));
        System.out.println(map.remove("banana"));
        System.out.println(map);
        map.entrySet(); 
        System.out.println(map.keySet());
        System.out.println(map.values());    
        System.out.println(map.entrySet());
       }
}
