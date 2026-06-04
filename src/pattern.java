import java.util.Scanner;
public class pattern{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        char ch = 'a';
        for(int i = 1;i<=n;i++){
            for(int j =1;j<=n;j++){
                if(i%2 == 0)
                    System.out.print(Character.toUpperCase(ch) + " ");
                else
                    System.out.print(ch+ " ");
            }
            ch++;
            System.out.println();
        }
    }
}















