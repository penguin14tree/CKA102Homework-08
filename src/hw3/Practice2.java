//請設計一隻程式,會亂數產生一個0~9的數字,然後可以玩猜數字遊戲,猜錯會顯示錯誤訊息,猜
//對則顯示正確訊息,如圖示結果:
package hw3;
import java.util.Scanner;

public class Practice2 {
	
	public static void main(String[] args) {
		System.out.println("開始猜數字吧!請輸入 0~9 的整數:");
		// 產生亂數
		int num = randomNum();
		// user輸入數字
		Scanner sc = new Scanner(System.in);
		int scNum = sc.nextInt();
		// 亂數使否與user輸入的相同
		guessNumber(num, scNum, sc);
	}
	// 產生亂數
	public static int randomNum() {
		int randomNum = (int)(Math.random() * 10);
//		System.out.println(randomNum);
		return randomNum;
	}
	
	// 亂數使否與user輸入的相同
	public static void guessNumber(int num, int scNum,Scanner sc) {
		while(num != scNum){ //我不知道這個num是不是main的。
			System.out.println("猜錯囉");
			scNum = sc.nextInt();
		}
		System.out.println("答對了，答案就是"+num);
//		return num == scNum;
		
		sc.close();
	}
}
