package dp.decorator;

public class ExeTimeCaluator implements Calculator {

	private Calculator delegate;// 인턴페이스
	
	public ExeTimeCaluator(Calculator delegate) {
		this.delegate = delegate;
	}
	
	@Override
	public long factorial(long num) {
		long start = System.nanoTime();
		
		long result =  delegate.factorial(num);
		
		long stop = System.nanoTime();
		System.out.println((stop - start) + " 나노초");
		return result;
	}
	
}
