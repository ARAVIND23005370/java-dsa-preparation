package Hash_map;
import java.util.*;
public class Hash_map
{
    static void main() {
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1,"Thatha");
        map.put(2,"Ramesh(Dad)");
        map.put(3,"Devi(Mom)");
        map.put(4,"Anand(Bro)");
        map.put(5,"Aravind(Me)");
        for(Map.Entry<Integer,String> entry : map.entrySet())
        {
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
//        System.out.println(map.get(2));
//        System.out.println(map.containsKey(2));
//        System.out.println(map.remove(5));
    }

}

