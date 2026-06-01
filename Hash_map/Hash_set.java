package Hash_map;
import java.util.*;
public class Hash_set {
    static void main()
    {

        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);
        for(Integer num:set)
        {
            System.out.println(num);
        }
        System.out.println(set.contains(3));
        System.out.println(set.remove(5));
    }

}
