import java.util.Scanner;
class PowerOfDigit
{
	public static void main(String[] args)
	{
		int product=1;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=scan.nextInt();
		
		while(n>0)
		{
		int num=n%10;
		product=product*num;
		n=n/10;
		}
		
		System.out.println(product);
		
	}
	   
}