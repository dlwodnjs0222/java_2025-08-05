package dp.decorator;

public class Main {
	public static void main(String[] atgs) {
		ExeTimeCaluator cal1 = new ExeTimeCaluator(new ImprCalcuator());
		System.out.println(cal1.factorial(15));
		System.out.println("==========================");
		ExeTimeCaluator cal2 = new ExeTimeCaluator(new RecCalcurator());
		System.out.println(cal2.factorial(15));
	}
}
