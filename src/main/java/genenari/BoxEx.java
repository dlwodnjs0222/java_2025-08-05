package genenari;

class Apple {
	
}

public class BoxEx {
	public static void main(String[] args) {
		Box<String> box = new Box<String>();
		box.set("aaa"); //자동 형변환
		String name = box.get(); //수동 형변환
		System.out.println(name);
		
		Box<Apple> box1 = new Box<Apple>();
		box1.set(new Apple()); //자동 형변환
		Apple apple = box1.get();//수동 형변환
		System.out.println(apple);
	}
}
