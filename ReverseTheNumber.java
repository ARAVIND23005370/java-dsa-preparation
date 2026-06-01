public class ReverseTheNumber {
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
        int[] arr = {10,2,13,42,5};
        rev(arr,0, arr.length-1);
        for(int i:arr)
        {
            System.out.print(i+"/ ");
       }

    }
}
