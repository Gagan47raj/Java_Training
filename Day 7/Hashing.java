
import java.util.HashSet;






class Hashing{
    public static void main(String args[])
    {
        // HashSet : it store only unique value
        // even if you try to insert a value that is already
        // in hashtable it will only the unique one

        // set doesn't follows order to maintain element

        // {1,2,3,4}
        // 3 = {1,2,3,4}
        // HashSet<Integer> set = new HashSet<>();
        // set.add(10);
        // set.add(20);
        // set.add(30);
        // set.add(40);
        // set.add(35);
        // System.out.println(set);
        // set.add(10);
        // System.out.println(set);

        // set.remove(10);

        // System.out.println(set);

        // System.out.println(set.contains(50));

        // System.out.println(set.size());

        // System.out.println(set.isEmpty());
        // set.clear(); // to remove all elements
        // System.out.println(set.isEmpty());


        // HashMap : store elements in key-value pair
        // {key : value}
        // key must be unique
        // value can be duplicate
        // {1 : "abc"}
        // {2 : "abc"}
        // if key is same then value will get update but
        // key will remain as it is
        // HashMap<Integer,String> map = new HashMap<>();
        // map.put(1, "Aman"); // insert data
        // map.put(2, "Aman");
        // map.put(3, "abc");
        // map.put(4, "xyz");

        // System.out.println(map);

        // System.out.println(map.containsKey(3));
        // System.out.println(map.containsKey(10));

        // System.out.println(map.containsValue("Aman"));
        // System.out.println(map.containsValue("Ritik"));
        
        // map.remove(4);
        // System.out.println(map);

        int arr1[] = {1,2,2,2,3,4}; // = 1 2 3 4
        int arr2[] = {3,1,2,4}; // = 1 2 3 4

        HashSet<Integer> set = new HashSet<>();

        for(int i : arr1)
        {
            set.add(i);
        }

        for(int i : arr2)
        {
            set.add(i);
        }

        System.out.println(set);

    }
}