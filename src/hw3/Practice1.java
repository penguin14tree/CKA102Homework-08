package hw3;
import java.util.Scanner;
import java.util.NoSuchElementException;

public class Practice1{	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Input numbers:");
		
		double[] sides = new double[3];
		for(int i = 0; i < 3; i++) {			
			sides[i] = inputNum(sc);
		}
		String result = whichTri(sides);
		System.out.println(result);
	}
	

	public static double inputNum(Scanner sc) {
		while (sc.hasNextLine()){
			if(sc.hasNextDouble()){
				double d = sc.nextDouble();
				return d;
			}else {
				System.out.println("Renew your input.");
				sc.nextLine();
				continue;
			}//提示使用者重新輸入，直到輸入合法數字。
		}
		throw new NoSuchElementException("Input ended.");
	}
			
	public static String whichTri(double[] sides) {
					
		double a = sides[0];
		double b = sides[1];
		double c = sides[2];
		
		if(a > 0 && b > 0 && c > 0 && a + b > c && b + c > a && a + c > b) {
			double epsilon = 0.000001;
			if(Math.abs(a - b) < epsilon && Math.abs(a - c) < epsilon) {
				return "正三角形";
			}else if(Math.abs(a - b) < epsilon || Math.abs(a - c) < epsilon || Math.abs(b - c) < epsilon) {
				return "等腰三角形";
			}else{
				return "其他三角形";
			}
		}else{
			return "非三角形";
		}
	}
}
