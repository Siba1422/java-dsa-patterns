import java.util.Scanner;
public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        boolean IsPrime = Prime(n);
        if (IsPrime){
            System.out.print("Your number is prime ");
        }
        else{
            System.out.print("not prime");
        }


    }
    public static boolean Prime(int n){
        int i = 2;
        while(i<n) {
            if (n % i == 0) {
                return false;
            }
            i++;
        }
        return true;
    }
}
