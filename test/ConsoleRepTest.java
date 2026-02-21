import java.util.Scanner;

public class ConsoleRepTest {
	private final static PrintUtil P = PrintUtil.getInstance();

	public static void main(String[] s){
		Scanner sc = new Scanner(System.in);

		while (true) {
			P.pl("(i) - type 'q' or 'quit' to exit the program.");
			P.p("type something:~ ");
			String in = sc.nextLine();

			if (canExit(in.toLowerCase())) break;

			for (int i = 0; i < in.length(); i++) {
				
				for (int j = 32; j < 127; j++) {
					P.p("\r" + in.substring(0, i) + (char) j);

					if (in.charAt(i) == (char) j) break;
					
					try {
						Thread.sleep(6);
					} catch (Exception e) {
						e.printStackTrace();
					}				
				}
				//P.f();
				//P.p("\r" + in.charAt(i));
			}
			P.pl(' ');
		}
		
		P.pl("© marudham t s");
		sc.close();
	}

	private static boolean canExit(String s) {
		return s.equals("q") || s.equals("quit");
	}
}
