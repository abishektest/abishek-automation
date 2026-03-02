import java.util.Scanner;

public class reversematrix {

	public static void main(String[] args) {
		int size;	
Scanner sc = new Scanner(System.in);
System.out.print("Enter the length of no. : ");
size = sc.nextInt();
int a[]=new int[size];
System.out.print("Enter the arry elements");
for(int i=0;i<size;i++) {
	a[i]=sc.nextInt();
}
int b=size/2;
for(int i=0;i<=size;i++) {
	if(b>i) {
		System.out.print(a[i] + " ");
}
}
for(int i=size-1;i>=0;i--) {
	if(i>=b) {
		System.out.print(a[i] + " ");
}
}
}
	}

