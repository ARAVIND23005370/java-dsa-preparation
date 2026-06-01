package Hash_map;

import java.util.HashMap;

public class Jewels_Qn
{
    public int numJewelsInStones(String jewels, String stones)
    {
        HashMap<Integer,Character> map = new HashMap<>();

        for(int i = 0; i < jewels.length(); i++)
        {
            if(!map.containsKey(i))
                map.put(i, jewels.charAt(i));
        }

        int count = 0;

        for(int i = 0; i < stones.length(); i++)
        {
            if(map.containsValue(stones.charAt(i)))
                count++;
        }

        return count;
    }

    public static void main(String[] args)
    {
        Jewels_Qn obj = new Jewels_Qn();

        String jewels = "aA";
        String stones = "aAAbbbb";

        int result = obj.numJewelsInStones(jewels, stones);

        System.out.println("Number of jewels in stones: " + result);
    }
}
