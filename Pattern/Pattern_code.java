import java.util.Scanner;

public class Pattern_code
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER");
        int n = sc.nextInt();
        int count=1;
        int even=2;
        for(int i=1;i<=n;i++)
        {
            int odd=i*(i+1)/2;

            for(int j=1;j<=i;j++)
            {
                if(i%2==1)
                {
                    System.out.print(odd+" ");
                    odd--;

                }
                else {
                    System.out.print(even +" ");
                    even++;
                }

            }
            System.out.println();
        }

    }
}
