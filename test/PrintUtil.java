public class PrintUtil {
	private static PrintUtil pu;

	private PrintUtil() {}

	public static PrintUtil getInstance() {
		if (pu == null) new PrintUtil();
		return pu;
	}

	public static void pl(Object o){
		System.out.println(o.toString());
	}
	
	public static void p(Object o){
		System.out.print(o.toString());
	}
	
	public static void f(){
		System.out.flush();
	}
}
