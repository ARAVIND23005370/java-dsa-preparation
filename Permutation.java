import static java.util.Collections.swap;
import java.util.*;

public class Permutation {

    void fun_v2(int [] arr,int work_ind,List<List<Integer>> res)
    {
        if(work_ind==arr.length-1)
        {
            List<Integer> lis=new ArrayList<Integer>();
            for(int ind=0;ind<arr.length;ind++)
                lis.add(arr[ind]);
            res.add(lis);
            return;
        }
        int swap_ind;
        for(swap_ind=work_ind;swap_ind<arr.length;swap_ind++)
        {
            swap(Collections.singletonList(arr),work_ind,swap_ind);//do
            fun_v2(arr,work_ind+1,res);
            swap(Collections.singletonList(arr),work_ind,swap_ind);//undo
        }
    }
}
