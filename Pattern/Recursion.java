package Pattern;

public class Recursion {
//    static void main() {
////        Scanner sc = new Scanner(System.in);
////        int num = sc.nextInt();
//        int[] arr = {1,2,3,4,5,7,6};
//        int num = 0;
//        boolean res = sortedornot(arr,num);
//        if(res==true)
//        {
//            System.out.println("Yes");
//        }
//        else {
//            System.out.println("No");
//        }
//    }
//    static boolean sortedornot(int[] arr,int num)
//    {
//        if(num==arr.length-1) {
//            return true;
//        }
//        if(arr[num]>arr[num+1])
//        {
//            return false;
//        }
//        return sortedornot(arr,num+1);
//    }

//static void main() {
////        Scanner sc = new Scanner(System.in);
////        int num = sc.nextInt();
//    int[] arr = {1, 2, 3, 4, 5, 7, 6};
//    int num = 0;
//    int target = 10;
//    boolean res = searchElement(arr,num,target);
//        if(res==true)
//        {
//            System.out.println("Yes");
//        }
//        else {
//            System.out.println("No");
//        }
//
//    }
//    static boolean searchElement(int[] arr, int num,int target)
//    {
//       if(num==arr.length)
//       {
//           return false;
//       }
//       if(arr[num]==target)
//       {
//           return true;
//       }
//       return searchElement(arr,num+1,target);
//    }
static void main() {
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();
    int num = 5;
    prime(num,2);
}
    static void prime( int num,int i) {
        if (num <= 1)
        {
            System.out.println("Not prime");
        return;
    }
        if(i*i>num) {
            System.out.println("Its is prime");
            return;
        }
        if(num % i == 0)
        {
            System.out.println("Not prime");
            return;
        }
        prime(num,i+1);
    }
}
