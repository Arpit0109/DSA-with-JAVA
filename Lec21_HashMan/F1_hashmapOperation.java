
import java.util.HashMap;
import java.util.Set;

public class F1_hashmapOperation {

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("chinal", 120);
        map.put("ind", 100);
        map.put("america", 90);

        //    System.out.println( map.get("ind"));
        //     map.remove("america");
        //     System.out.println(map.containsKey("ch"));
        //     System.out.println(map);
        //     map.clear();
        //     System.out.println(map.isEmpty());
        Set<String> keys = map.keySet();

        for (String key : keys) {
            System.out.println("key = " + key + "," + " value = " + map.get(key));

        }
    }

}
