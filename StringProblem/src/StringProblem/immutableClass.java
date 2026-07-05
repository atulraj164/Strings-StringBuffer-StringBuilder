package StringProblem;

public class immutableClass {
	
 public static void main(String[] args) {
	
	 Test t1=new Test(1);
	 Test t2=t1.modify(1);
	 System.out.println(t1==t2);
	 Test t3=t1.modify(100);
	 System.out.println(t1==t3);
}
}
