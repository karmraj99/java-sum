import java.util.*;

public class sum {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the First number ");
        int a = sc.nextInt();

        System.out.print("Enter the Second number ");
        int b = sc.nextInt();

        int sum = a+b;
        System.out.print("The sum is "+sum);

        sc.close();
    }
}
