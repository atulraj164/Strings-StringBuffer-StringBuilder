package StringProblem;

public class ReverseSentence {
        public static void main(String[] args) {
        	
			String s="I love Running";
			
			int start=0;
			int end=s.length()-1;
			
			char[] s1=new char[s.length()];
			
			while(start<end) {
			if(s.charAt(start)==' ') {
				s1[start]=' ';
				start++;
			}
			if(s.charAt(end)==' ') {
				s1[end]=' ';
				end--;
			}else {
				s1[start]=s.charAt(end);
				s1[end]=s.charAt(start);
				end--;
				start++;
			}
			}
			System.out.println(s1);
		}
}
