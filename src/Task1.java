import java.util.Scanner;

public class Task1 {
    static int x=1215, v=5;
    static int k=0;
    public static int count(int a, int b){
        k++;
        if(a==0){
            return 0;
        }

        return a%b+count(a/b,b);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        if (b<2) {
            System.out.println("Wrong input");
            return;
        }
        if (n<0) {
            n=-n;
        }

        System.out.println(count(n, b));
    }

}
