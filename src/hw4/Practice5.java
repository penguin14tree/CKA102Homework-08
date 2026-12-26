//請設計由鍵盤輸入三個整數,分別代表西元yyyy年,mm月,dd日,
//執行後會顯示是該年的第幾天
//例:輸入 1984 9 8 三個號碼後,程式會顯示「輸入的日期為該年第252天」
package hw4;

import java.time.LocalDate;
import java.util.Scanner;

public class Practice5 {
	public static void main(String[] args) {
		System.out.println("依序輸入年月日");
		Scanner sc = new Scanner(System.in);
		int year = sc.nextInt();
		int month = sc.nextInt();
		int date = sc.nextInt();
		LocalDate inputDate = LocalDate.of(year, month, date);
		int dateConverted = inputDate.getDayOfYear();
		System.out.println("輸入的日期為" + year +"年第" + dateConverted + "天");
	}
}
