import java.util.Scanner;

public class reverse_string {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
System.out.println("Please enter the sentence");
String sen = sc.nextLine();
String[] word = sen.split(" ");
StringBuilder res = new StringBuilder();
System.out.println("enter the word to reverse");
String cha =sc.nextLine();
for(int i=0;i<word.length;i++) {
	String words = word[i];
if (words.equals(cha)) {
	 StringBuilder rev = new StringBuilder(words);
	 res.append(rev.reverse().toString());
}
else {
	res.append(words);

}
if(i<word.length-1)
{
	res.append(" ");
	}
	}
System.out.println(res);
	}
}
