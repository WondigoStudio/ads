import java.util.Scanner;

public class Task6 {
    static int x=1215, v=5;
    static int k1=0;
    static int k2=0;
    static void tower(int n, char from, char to, char via) {
        k1++;
        if (n == 0) return;
        tower(n-1, from, via, to);
        k2++;
        System.out.println("disk "+n+": "+from+" -> "+to);
        tower(n-1, via, to, from);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        tower(n, 'A', 'С', 'B');
        if(n<=0){
            System.out.println("Wrong input");
            return;
        }
        System.out.println("moves "+k2);
        System.out.println("calls "+k1);
    }

}
