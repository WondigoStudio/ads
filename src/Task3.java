import java.util.Scanner;

public class Task3 {
    static int x=1215, v=5;
    static int k1=0;
    static int k2=0;

    public static int power1(int a, int n, int m){
        k1++;
        if(n==0) {
            return 1;
        }
        return (a*power1(a,n-1, m))%m;
    }
    public static int power2(int a, int n, int m){
        k2++;
        if(n==0) {
            return 1;
        }
        int h=power2(a,n/2, m);
        int r=(h*h)%m;
        if(n%2!=0){
            r=(r*a)%m;
        }
        return r;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int n = sc.nextInt();
        int m = sc.nextInt();
        if(m<=0 || n<0){
            System.out.println("Wrong input");
            return;
        }

        System.out.println(power1(a, n, m));
        System.out.println("calls = " + k1);
        System.out.println(power2(a, n, m));
        System.out.println("calls = " + k2);
    }
}
