import java.util.Scanner;

public class myPow {

    static int mypow(int x,int n)
    {
        if(n==0)
            return 1;
        if(n<0)
        {
            return 1/mypow(x,-n);
        }
        return x*mypow(x,n-1);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE BASE VALUE: ");
        int base = sc.nextInt();
        System.out.println("ENTER THE EXPO VALUE: ");
        int expo = sc.nextInt();
        int powOf= mypow(base,expo);
        System.out.println(powOf);
    }
}

