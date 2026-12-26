package hw6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalTest {
	public static void main(String[] args) {
		Calculator calculator = new Calculator();
		Scanner sc = new Scanner(System.in);
		boolean isTrue = true;
		
		while (isTrue) {
			try {
				System.out.println("input x:");
				int x = sc.nextInt();
				System.out.println("input y:");
				int y = sc.nextInt();
				System.out.println(calculator.powerXY(x, y));
				isTrue = false;
			} catch (CalException ce){
				System.out.println(ce.getMessage());
			} catch (InputMismatchException ime) {
				System.out.println("format is not right");
				sc.next();
			}
		}
		sc.close();
	}
}
