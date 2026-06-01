package Hash_map;

import java.util.*;

class findDisappearedNumbers {

    public List<Integer> findDisappearedNumbers(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        for(int i = 1; i <= nums.length; i++) {
            if(!set.contains(i)) {
                list.add(i);
            }
        }

        return list;
    }

    public static void main(String[] args) {

        findDisappearedNumbers obj = new findDisappearedNumbers();

        int[] nums = {4,3,2,7,8,2,3,1};

        List<Integer> result = obj.findDisappearedNumbers(nums);

        System.out.println(result);
    }
}
