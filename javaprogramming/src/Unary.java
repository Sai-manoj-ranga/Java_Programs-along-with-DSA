
public class Unary {

	public static void main(String[] args) {
		int x=10;
		if(x++>10) {
			System.out.println("A");
		}
		else if(++x>11) {
			System.out.println("B");
		}
		else {
			System.out.println("C");
		}
		System.out.println(x);
	}

}
