import java.util.HashMap;

public class HashingDemo {

    public static void showHash() {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("Food", 200);
        map.put("Travel", 500);
        map.put("Shopping", 800);

        System.out.println("Hashing Example:");

        for (String key : map.keySet()) {

            System.out.println(key + " : " + map.get(key));

        }
    }
}