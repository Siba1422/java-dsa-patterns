import java.util.Scanner;
public class numberPattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n= ");
        int n = sc.nextInt();
        for(int i = 1;i<=n;i++){           // line
            for(int j = 1;j<=n;j++){       // columns
                System.out.print((char)(j+96)+" ");
            }
            System.out.println();
        }
    }
}
