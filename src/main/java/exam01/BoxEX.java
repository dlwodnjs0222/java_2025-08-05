package exam01;

class Apple {
	
}

public class BoxEX {
	public static void main(String[] args) {
//		Object Obj = "rkskek";
//		Object Obj1 = 123;
		
		Box01 box = new Box01();
		box.set("aaa"); //자동 형변환
		String name = (String) box.get(); //수동 형변환
		System.out.println(name);
		
		Box01 box1 = new Box01();
		box1.set(new Apple()); //자동 형변환
		Apple apple = (Apple) box1.get();//수동 형변환
		System.out.println(apple);
	}
}
