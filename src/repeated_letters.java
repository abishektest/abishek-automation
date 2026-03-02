import java.util.Scanner;

public class repeated_letters {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Please type the sentence : ");
		String sen = sc.nextLine();
		int count;
		int len=sen.length();
		char rep[]=sen.toCharArray();
		for(int i=0;i<=len-1;i++) {
			count = 1;
			
			for(int j=i+1;j<=len-1;j++) {
				if(sen.charAt(i)==sen.charAt(j))
				{
					count++;
					rep[j]='0';
					
				}
								
			}if(rep[i]!='0'&& rep[i]!= ' ')
			{
				System.out.println(rep[i] + "=" + count);
			}
			
			
			
			}

	}

}
