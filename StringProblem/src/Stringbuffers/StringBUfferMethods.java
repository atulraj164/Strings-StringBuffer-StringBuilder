package Stringbuffers;

public class StringBUfferMethods {
  public static void main(String[] args) {
	
	  StringBuffer sb=new StringBuffer("hello");
	  sb.append(5);
	  sb.append("saud");
	  System.out.println(sb);
	  System.out.println(sb.charAt(0));
	  sb.delete(2, 5);
	  System.out.println(sb);
	  sb.deleteCharAt(2);
	  System.out.println(sb);
	 System.out.println(sb.reverse());
	   sb.ensureCapacity(100);
	  System.out.println(sb.capacity());
	  
	  
}
}
