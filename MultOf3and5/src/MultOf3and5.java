import java.util.Scanner;

public class MultOf3and5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		
		if(n%3==0 && n%5==0 && n%7==0)
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("no");
		}

	}

}