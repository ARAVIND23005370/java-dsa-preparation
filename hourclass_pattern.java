import java.util.*;

public class hourclass_pattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = n; i >=1; i--) {
            for(int space=0;space<n-i;space++)
            {
                System.out.print(" ");
            }
            for(int j = 0; j < (i*2)-1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i = 2; i <=n; i++) {
            for(int space=0;space<n-i;space++)
            {
                System.out.print(" ");
            }
            for(int j = 0; j <(i*2)-1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}