package Pattern;

import java.util.Scanner;

public class Zigzag {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=1;
        for(int i=1;i<=n;i++)
        {
            if(i%2!=0) {
                for (int j = 0; j < n; j++) {
                    System.out.print(count + " ");
                    count++;
                }
            }
            else {
                int temp=count+n-1;
                for(int j=0;j<n;j++) {
                    System.out.print(count + " ");
                    temp--;
                    count++;
                }
            }
            System.out.println();
        }
    }
}
