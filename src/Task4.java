import java.util.Scanner;

public class Task4 {
    static int x=1215, v=5;
    static int k1=0;
    static int k2=0;
    static int p;
    static int q;
    public static int g(int a){
        k1++;
        if(a==0){
            return p;
        }
        if(a==1){
            return q;
        }
        return g(a-1)+g(a-2);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        p = sc.nextInt();
        q = sc.nextInt();
        int n = sc.nextInt();
        if(n<=1){
            System.out.println("Wrong input");
            return;
        }
        System.out.println(g(n));
        System.out.println("calls "+k1);
    }
}
