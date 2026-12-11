import java.util.Scanner;

public class Task2 {
    static int x=1215, v=5;
    static int k=0;
    public static int max(int[] a, int s){
        k++;
        if(s==0) {
            return a[s];
        }
        if (a[s] > a[s-1]) {
            a[s-1]=a[s];
        }
        return max(a,s-1);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<=0){
            System.out.println("Wrong input");
            return;
        }
        int[] a = new int [n];
        for(int i=0; i<n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println(max(a, n-1));
        System.out.println("calls " + k);
    }

}
