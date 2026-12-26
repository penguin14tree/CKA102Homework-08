//• 阿文上班時忘了帶錢包,想要向同事借錢,和他交情比較好的同事共有 5 個,
//其員工編號與身上現金列表如下:
//
//請設計一個程式,可以讓小華輸入欲借的金額後,便會顯示哪些員工編號的同事
//有錢可借他;並且統計有錢可借的總人數:例如輸入 1000 就顯示「有錢可借的
//員工編號: 25 19 27 共 3 人!」
package hw4;

import java.util.Scanner;

public class Practice4 {
	public static void main(String[] args) {
		int[][] empnoAmounts = { 
	              { 25, 32, 8, 19, 27 },
	              { 2500, 800, 500, 1000, 1200 } 
	            };
		System.out.println("請輸入預借的金額：");
		Scanner sc = new Scanner(System.in);
		int borrowedAmount = sc.nextInt();
		int canlendMan = 0;
		for (int i = 0; i < empnoAmounts[1].length;i++) {
			if (empnoAmounts[1][i] >= borrowedAmount) {
				System.out.print(empnoAmounts[0][i] + " ");
				canlendMan++;
			}
		}
		System.out.println();
		System.out.println("可借錢的朋友:" + canlendMan);
		
	}

}
