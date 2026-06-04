import java.util.Scanner;
public class rectPattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter n= ");
//        int n = sc.nextInt();
        for(int i = 1;i<=3;i++){           // line
            for(int j = 1;j<=5;j++){       // columns
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
