package Sorting;

import java.util.Arrays;

public class Merge_Sort {
    static void mergesort(int[]arr,int left,int right)
    {
        if(left>=right)
            return;
        int mid=left+(right-left)/2;
        mergesort(arr,left,mid);
        mergesort(arr,mid+1,right);
        merge(arr,left,mid,right);
    }
    static void merge(int[] arr,int l,int mid,int r)
    {
        int[] temp=new int[r-l+1];
        int i=l;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=r)
        {
            if(arr[i]<=arr[j])
            {
                temp[k++]=arr[i++];
            }
            else {
                temp[k++]=arr[j++];
            }
        }
        while(i<=mid)
        {
            temp[k++]=arr[i++];
        }
        while(j<=r)
        {
            temp[k++]=arr[j++];
        }
        for(int x=0;x< temp.length;x++)
        {
            arr[l+x]=temp[x];
        }
    }
    static void main(String[] args) {
        int[] arr = {3,4,5,2,9,10,7,6,1,8};
        mergesort(arr,0,arr.length-1);
        System.out.print(Arrays.toString(arr));

    }
}
