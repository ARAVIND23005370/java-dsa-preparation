import java.util.Scanner;

public class square_pattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<2*n-1;i++)
        {
            for(int j=0;j<2*n-1;j++)
            {
                int top=i;
                int left=j;
                int bottom=(2*n-2)-i;
                int right=(2*n-2)-j;

                int mindist = Math.min(Math.min(left,right),Math.min(top,bottom));
                System.out.print(n-mindist+" ");
            }
            System.out.println();
        }
    }
}
