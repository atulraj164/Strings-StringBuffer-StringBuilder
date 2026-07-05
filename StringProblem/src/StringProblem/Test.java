package StringProblem;

final class Test {
    //internaly immutability achived in string
	int i;
	
	public Test(int i) {
		this.i=i;
	}
	
	public Test modify(int i) {
		if(this.i==i) {
			return this;
		}else {
			return new Test(i);
		}
	}
	
}
