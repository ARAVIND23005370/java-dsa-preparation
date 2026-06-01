import java.util.Scanner;

public class ArmStrong {
    static int checkarm(int a) {
        if (a == 0) return 0;

        int count=(int)Math.log10(a)+1;
        int sum=0;
        while (a >0)
        {
            int digit= a%10;
            sum+=Math.pow(digit,count);
            a/=10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=checkarm(n);
        if(num==n)
        {
            System.out.println("ArmStrong");
        }
        else
        {
            System.out.println("Not ArmStrong");
        }
    }
}
