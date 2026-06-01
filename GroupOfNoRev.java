public class GroupOfNoRev {
    static void rev(int[] arr, int start , int end)
    {
        while(start<end)
        {
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

    static void main() {
        int[] arr = {10,20,30,40,50,60,70,80,90,100};
        int grp = 3;
        int start = 0;
        int end  = grp;
        for(int i=0;i<arr.length-1;i++)
        {

        }
    }
}
