import java.util.Scanner;
class Scan3
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to check whether the no is  + or - ");
		int number=sc.nextInt();
		if(number>0)
		{
			System.out.println("it is a positive number");
		}
		else if(number<0)
		{
			System.out.println("it is a negetive number");
			
		}
		else
		{
			System.out.println("pls enter a integer number");
		}
	}
}