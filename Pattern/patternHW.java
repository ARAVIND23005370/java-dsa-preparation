import java.util.ArrayList;
import java.util.Scanner;

class patternHW
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        int[] num = {1,2,3,4,55,66,77,88};
        int target = 55;
        int  res = search(num , target , 0 , num.length-1);
        System.out.println(res);
    }
         static int search(int[] num ,int target ,int  s ,int e) {
        if(s>e)
        {
            return -1;
        }
        int mid = s + (e-s)/2;
        if(num[mid]==target)
        {
            return mid;
        }
        if(target<num[mid])
        {
            return search(num , target,s,mid-1);
        }
        return  search(num,target,mid+1,e);
    }

}