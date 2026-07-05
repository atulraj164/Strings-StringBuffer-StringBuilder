package Stringbuffers;

public class StringBufferConstructors {
 public static void main(String[] args) {
	
	 //default constrcutor default capacity=16
	 StringBuffer sb=new StringBuffer();
	 System.out.println(sb.capacity());
	 sb.append("1234567890123456");
	 System.out.println(sb.capacity());
	sb.append("7");//after capacity exceeds new capacity created that is old+1*2
	System.out.println(sb.capacity());
	
	//with capacity
	 StringBuffer sb1=new StringBuffer(19);
	 
	 //with string
	 StringBuffer sb2=new StringBuffer("hello");
	 System.out.println(sb2.capacity());
	 
	 
}
}
