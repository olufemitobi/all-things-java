import java.util.Scanner;
public class main {
    public static void main(String[] args){
        int num1;
        int result = 0;
        char choice;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Factorial (!)");

        System.out.print("Enter the number you want to be x in x!: ");
        num1 = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Result: " + factorial(num1));

        System.out.println("Permutation and Combination: ");

        System.out.print("Permutation[P] or Combination[C]: ");
        choice = scanner.next().toUpperCase().charAt(0);

        if (choice == 'P'){
            int n,r;
            System.out.println("Input n and r in the order: ");
            System.out.print("N = ");
            n = scanner.nextInt();
            scanner.nextLine();
            System.out.print("R = ");
            r = scanner.nextInt();
            scanner.nextLine();
            result = perm(n,r);
        } else if (choice == 'C') {
            int n,r;
            System.out.println("Input n and r in the order: ");
            System.out.print("N = ");
            n = scanner.nextInt();
            scanner.nextLine();
            System.out.print("R = ");
            r = scanner.nextInt();
            scanner.nextLine();
            result = comb(n,r);
        } else {
            System.out.println("Input P/C dumb ass!!!");
        }

        System.out.println("Result: " + result);
    }
    static int factorial(int x){
        if(x == 0){
            return 1;
        } else{
        for (int i = x - 1; i != 0; i--){
            x *= i;
        }
        return x;
    }
        }
    static int perm(int x, int y){
        int a = 0;
        a = factorial(x)/factorial(x-y);
        return a;
    }
    static int comb(int x, int y){
        int b = 0;
        b = factorial(x)/factorial(y) * factorial(x-y);
        return b;
    }
}
