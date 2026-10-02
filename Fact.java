import java.util.Scanner;
class Fact
{
public static void main(String args[])
{
 Scanner scanner = new Scanner(System.in);
 System.out.print("Enter an integer: ");
 int n = scanner.nextInt();
long factorial=1;
if(n<0){
System.out.print("does not exist");}
else{
for(int i=1;i<=n;i++)
{
factorial*=i;}
System.out.print("Factorial is : "+factorial);}}}