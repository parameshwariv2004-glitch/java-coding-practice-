import java.util.Scanner;
class MulitipicationTable
{
	Public static void main(String[] args)
	{
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter what table you want ");
	int n =scan.nextInt();
	
	
		for(int i=1;i<=10;i++)
		{
			System.out.println(i+"*" +n  +"=" +(i*n));
		}
	}
	
}