import java.util.Scanner;
class PrimeNumber
{
	public static void main(String[] args)
	{
	System.out.println("Enter a Number");
	Scanner scan=new Scanner(System.in);
	int n=scan.nextInt();
	
	int count=0;
	for( int i=1;i<=n;i++)
	{
		if(n%i==0)
		{
		count=count+1;
		}
		
	}
			if(count==2)
				{
					System.out.println("This Number is PrimeNumber");
				}
			else 
				{
					System.out.println("This is not a primeNumer");
				}
					
	
}
}