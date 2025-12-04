import java.util.Scanner;
class example{
    public static void main(String[] args) {

        Scanner ab = new Scanner(System.in);
        System.out.println("enter a");
        int a = ab.nextInt();
        System.out.println("enter b");
        int b = ab.nextInt();
        int c = a + b;
        System.out.println(c);
    }

}