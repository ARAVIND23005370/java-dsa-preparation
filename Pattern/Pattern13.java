import java.util.Scanner;
public class Pattern13
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++) {
            for (int sp = 0; sp < n - i; sp++)
            {
                System.out.print(" ");
            }
            System.out.print("*");
            if (i > 1 && i < n)
            {
                for (int mid = 1; mid <= 2 * i - 3; mid++)
                {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            if(i==n)
            {
                for (int j = 1; j < (2 * n) - 1; j++)
                {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}

