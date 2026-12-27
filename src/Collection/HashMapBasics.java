package Collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapBasics {
    static void main() {
        Map<String, String> Mapping= new HashMap<>();
        Mapping.put("in", "India");
        Mapping.put("out", "Ukraine");
        // Mapping.put("out", "Uganda");..this will modify value of out from Ukraine to Uganda
        Mapping.put("us", "United States");
        System.out.println(Mapping);

        Map<String ,String> table = new HashMap<>();
        table.put("br", "Brazil");
        System.out.println("Before:" + table);
        table.putAll(Mapping);
        System.out.println("After:" + table);

        //Deletion
        table.remove("out");
        System.out.println(table);

        // size
        //System.out.println(table.size());
        //table.clear();
        //System.out.println(table.size());

        // it will create key value if something isn't present
        table.putIfAbsent("is", "India3");
        System.out.println(table);

        //get gives value of particular key
        System.out.println(table.get("br"));

        // if present then it will print value if not then will print default
        System.out.println(table.getOrDefault("usa", "NONE"));

        //this print true or false if value present or not respectively
        System.out.println(table.containsKey("us"));
        System.out.println(table.containsValue("USA"));

        // replace the value
        table.replace("us", "USA");
        System.out.println(table);

        //all keys
        Set<String> keyset= table.keySet();
        System.out.println(keyset);

        //all values
        Collection<String> valueset= table.values();
        System.out.println(valueset);

        //all the entries from the Map
        Set<Map.Entry<String, String>> en= table.entrySet();
        System.out.println(en);


        // All these methods are applicable for LINKEDHASHMAP and  TREEMAP !!



    }
}
