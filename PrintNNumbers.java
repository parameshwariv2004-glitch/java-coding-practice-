import java.util.Scanner;
 class PrintNNumbers
{
	public static void main(String[] args)
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = scan.nextInt();
		for(int i=0;i<=n;i++)
		{
			System.out.println(i);
		}
		
		
	}
}