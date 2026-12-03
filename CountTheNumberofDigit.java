import java.util.Scanner;
class CountTheNumberofDigit
{
	public static void main(String[] args)
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a numer");
		int n=scan.nextInt();
		int count=0;
		while(n>0)
		{
		 n=n/10;
		count=count+1;
		}
		System.out.println(count);
		
		
	}
}