import java.util.Scanner;

public class Task7 {
    static int x=1215, v=5;
    static int k1=0;
    static int k2=0;
    static int climb(int n) {
        k1++;
        if (n < 0) return 0;
        if (n == 0) return 1;
        return climb(n-1)+climb(n-2)+climb(n-3);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<=0){
            System.out.println("Wrong input");
            return;
        }
        System.out.println(climb(n));
        System.out.println("calls "+k1);
    }

}
