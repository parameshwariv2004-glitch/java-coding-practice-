import java.util.Scanner;
class PrintNEvenNumbers
{
	public static void main(String[] args)
	{
		System.out.println("Enter a Number");
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		for( int i=1;i<=n;i++)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
		}
	}
}