package exception01;

import java.util.InputMismatchException;
import java.util.Scanner;

class MyExceptiontx extends Exception{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public MyExceptiontx(String msg) {
		super(msg);
	}
}

public class ExceptionText {
	
	public static int inputNum() throws InputMismatchException, MyExceptiontx {
		Scanner sc = new Scanner(System.in);
		System.out.print("입력> ");
		
		int num = sc.nextInt();
		System.out.println(num);
		sc.close();
		if (num < 0) {
			throw new MyExceptiontx("0보다 커야함");
		}
		return num;
	}
	
	public static void main(String[] args) {
		try {
			int num = inputNum();
			System.out.println(num);
		} catch (InputMismatchException e) {
			System.out.println("입력 오류");
		} catch (MyExceptiontx e) {
			System.out.println(e.getMessage());
		}
		
		
//		String str = sc.nextLine();
//		System.out.println(str);
		
	}
}
