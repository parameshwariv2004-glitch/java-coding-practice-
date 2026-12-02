import java.util.Scanner;
class Reverse
{
	public static void main(String[] args)
	{
		System.out.println("Enter a Number");
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int rev=0;
		while(n>0)
		{
			int num=n%10;
			rev=rev*10+num;
			n=n/10;
		}
		System.out.println(rev);
	}
}