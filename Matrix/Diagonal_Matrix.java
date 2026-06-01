package Matrix;

public class Diagonal_Matrix {

    public static void main(String[] args) {

        int[][] arr = {
                {1, 2, 3, 4, 5},
                {6,7,8,9,10},
                {11,12,13,14,15},
                {16,17,18,19,20},
                {21,22,23,24,25}
        };

        int n = arr.length;
        int m = arr[0].length;
        for(int i=0;i<n;i++)
        {
            int row=i;
            for(int j=0;j<=i;j++)
            {
                System.out.print(arr[row][j]+" ");
                row--;
            }
            System.out.println();
        }
        for(int i=1;i<m;i++)
        {
            int t=n-1;
            for(int j=i;j<m && t>0;j++)
            {
                System.out.print(arr[t][j]+" ");
                t--;
            }
            System.out.println();
        }
    }
}
