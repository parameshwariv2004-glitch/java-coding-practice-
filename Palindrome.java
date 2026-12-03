import java.util.Scanner;
class palindrome
{   
	public static void main(String[] args)
	{
    Scanner scan=new Scanner(System.in);
	System.out.println("enter a number:");
	int original=scan.nextInt();
	int rev=0;
	int n=original;
 
	while(n>0)
	{
		int num=n%10;
		rev=rev*10+num;
		n=n/10;
	}
	if(rev==original)
	{
		System.out.println("This number is palindrome");
		
	}
	else
	{
		System.out.println("Not a palindrome");
	}
		
}
}