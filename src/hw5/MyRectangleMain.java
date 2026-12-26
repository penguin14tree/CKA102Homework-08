//(1) 使用public MyRectangle()建構子建立物件,設定width, depth為10, 20,透過getArea()印出結果
//(2) 使用public MyRectangle(double width, double depth)建構子建立物件,設定設定width, depth為10, 20,透過getArea()印出結果
package hw5;

public class MyRectangleMain {
	public static void main(String[] args) {
		MyRectangle rec = new MyRectangle();
		rec.setWidth(10);
		rec.setDepth(20);
		System.out.println(rec.getArea());

		MyRectangle rec2 = new MyRectangle(10, 20);
		System.out.println(rec2.getArea());

	}

}
