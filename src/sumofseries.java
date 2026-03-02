import java.util.Scanner;

public class sumofseries {

	public static void main(String[] args) {
		
		//int a=0;
		int r=0;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the length of series :");
		int j = sc.nextInt();
		for(int i=0;i<=j;i++) 
		{
			r=r+i;
			//a++;		
		}
System.out.print("Sum of series : "+ r);
	}

}
