import java.util.Scanner;
public class Gcd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n1 = sc.nextInt();
        System.out.print("Enter number: ");
        int n2 = sc.nextInt();
        int lcm = Lcm(n1,n2);
        System.out.print("Lcm of the 2 numbers is: " + lcm);
    }

    public static int Lcm(int n1,int n2){
        int  i = 1;
        while(true){
            int factor = n1*i;
            if(factor % n2 == 0){
                return factor;
            }
            i++;
        }

    }
}
