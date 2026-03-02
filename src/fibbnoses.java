
public class fibbnoses {

	public static void main(String[] args) {
		int a=0, b=1;
		for(int i=1;i<=10;i++) {
			int c=b+a;
			a=b;
			b=c;
			System.out.print(c + " ");
		
		}

	}

}
