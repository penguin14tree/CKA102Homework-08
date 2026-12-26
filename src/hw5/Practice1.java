//請設計一個方法為starSquare(int width, int height),當使用者鍵盤輸入寬與高時,即會印出對應的*長方形,如
//圖:
package hw5;

import java.util.Scanner;

public class Practice1 {
	public void starSquare(int width, int height) {
		for (int i = 0; i < height; i++) {
			for (int j = 0; j < width; j++) {
				System.out.print("*");	
			}
			System.out.println();
		}
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("input width");
		int width = sc.nextInt();
		System.out.println("input height");
		int height = sc.nextInt();
		Practice1 pr = new Practice1();
		pr.starSquare(width, height);
	}
}
