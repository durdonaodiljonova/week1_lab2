import java.util.Scanner;

public class problem2 {
    public static void main(String[] args){
        System.out.print("Enter you name: ");
        Scanner hello = new Scanner(System.in);
        String name = hello.nextLine();
        System.out.printf("%n%-6s %-10s", "Hello,", name);

        hello.close();
    }
}
