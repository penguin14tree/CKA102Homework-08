package hw3;

import java.util.Scanner;

//阿文很喜歡簽大樂透(1~49),但他是個善變的人,上次討厭數字是4,但這次他想要依心情決定討
//厭哪個數字,請您設計一隻程式,讓阿文可以輸入他不想要的數字(1~9),畫面會顯示他可以選擇
//的號碼與總數

//(進階挑戰:輸入不要的數字後,直接亂數印出6個號碼且不得重複)
public class Practice3 {
	// 產生亂數1-49(math.random)
	
	public static void main(String[] args) {		
		System.out.println("你討厭哪個1~9的整數:");
		// user輸入數字
		Scanner scHate = new Scanner(System.in);
		int numHate = scHate.nextInt();
		int counts = 0;
		for (int i = 1; i < 50; i++) {
			if (numHate == i % 10 || numHate == i / 10) {
				continue;
			} 
			System.out.print(i + "\t");
			counts++; //why not counts =+ 1;因為要是counts += 1
			
			//下面這行在幹嘛?一訂要加嗎?
			//每印出 6 個符合條件的號碼，就換行
			if (counts % 6 == 0)
				System.out.println();
		}
		
		
		System.out.println("可選" + counts +"個數字");
		
		scHate.close();
	}
}


