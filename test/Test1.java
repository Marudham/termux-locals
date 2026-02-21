import java.util.Scanner;

public class Test1 {
	public static void main(String a[]){
		Scanner sc = new Scanner(System.in);
		p("type something:~ ");
		String in = sc.nextLine();
		pl("input: "+in);
		sc.close();
	}

	private static void pl(Object o){
		System.out.println(o.toString());
	}

	private static void p(Object o){
		System.out.print(o.toString());
	}
}
