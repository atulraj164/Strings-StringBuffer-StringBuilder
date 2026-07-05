package StringProblem;

public class StringStorage {
public static void main(String[] args) {
	String s=new String("hi");
	String s1=s.toString();
	String s2=s.toLowerCase();
	String s3=s.toUpperCase();//any change in string wil create a new object
	
	System.out.println(s==s2);
	
}
}
