import java.util.Arrays;

public class RevParticularNo {
    static void RevParticularNo(int[] arr,int start,int end )
    {
        while(start<end)
        {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    static void main() {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        RevParticularNo(arr,2,5);
        System.out.println(Arrays.toString(arr));
    }
}
