import java.util.Scanner;
class Swap
{
public static void main(String args[])
{
 Scanner scanner = new Scanner(System.in);
 System.out.print("Enter a number: ");
 int a = scanner.nextInt();
System.out.print("Enter another number: ");
 int b = scanner.nextInt();
int temp;
temp=a;
a=b;
b=temp;
System.out.println("After Swapping:");
System.out.println("a = " +a);
System.out.println("b = " +b);
}}


