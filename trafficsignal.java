import java.util.Scanner;
public class trafficsignal
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter signal colour");
String signal=sc.next();

switch(signal)
{
case "R":
System.out.println("stop");
break;
case "Y":
System.out.println("wait");
break;
case "G":
System.out.println("go");
break;
default:
System.out.println("invalid colour");
}
}
}
