
public class Cobjects {
	static int count=0;
	Cobjects(){
		count++;
	}
	void display() {
		System.out.println(count);
	}
	public static void main(String[] args) {
		Cobjects ob1=new Cobjects(); 
		Cobjects ob2=new Cobjects(); 
		Cobjects ob3=new Cobjects(); 
		Cobjects ob4=new Cobjects(); 
		Cobjects ob5=new Cobjects(); 
		Cobjects ob6=new Cobjects(); 
		Cobjects ob7=new Cobjects(); 
		Cobjects o=new Cobjects(); 
		System.out.println("Count: "+count);
	}

}
