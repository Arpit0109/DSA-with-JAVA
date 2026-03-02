
import java.util.HashMap;

public class F5_Itenerary_from_ticket {

    static String Find_Start_key(HashMap<String, String> map) {
        HashMap<String, String> revmap = new HashMap<>();

        for (String key : map.keySet()) {
            revmap.put(map.get(key), key);
        }

        for (String key : map.keySet()) {
            if (!revmap.containsKey(key)) {
                return key;
            }
        }

        return null;
    }

    static void Find_path(String start, HashMap<String, String> map) {

        System.out.print(start);

        for (String key : map.keySet()) {
            System.out.print(" --> " + map.get(start));
            start = map.get(start);
        }

    }

    public static void main(String[] args) {

        HashMap<String, String> map = new HashMap<>();

        map.put("chennai", "bengaluru");
        map.put("mumbai", "delhi");
        map.put("goa", "chennai");
        map.put("delhi", "goa");

        String start = Find_Start_key(map);

        Find_path(start, map);

    }
}
