import java.util.Scanner;
public class numPattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n= ");
        int n = sc.nextInt();
        for(int i = 1;i<=n;i++){           // line
            for(int j = 1;j<=n;j++){       // columns
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
