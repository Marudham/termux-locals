import java.util.Scanner;

public class Test2 {
	public static void main(String a[]){
		Scanner sc = new Scanner(System.in);
		pl("(i) - type 'q' or 'quit' to exit the program.");
		while (true) {
			p("type something:~ ");
			String in = sc.nextLine();
			if (canExit(in.toLowerCase())) break;
			pl("input: "+in);
		}
		sc.close();
		pl("© marudham t s");
	}

	private static boolean canExit(String s) {
		return s.equals("q") || s.equals("quit");
	}

	private static void pl(Object o){
		System.out.println(o.toString());
	}

	private static void p(Object o){
		System.out.print(o.toString());
	}
}
