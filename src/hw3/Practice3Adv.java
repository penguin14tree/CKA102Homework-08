package hw3;

import java.util.Arrays;
import java.util.Scanner;

public class Practice3Adv {
	// 產生亂數
	public static int getRandomNum() {
//		int randomNum = (int)(Math.random() * 49)+1;
//		System.out.println(randomNum);
		return (int)(Math.random() * 49)+1;
	}
	
	// 判斷是否包含討厭的數字
    public static boolean containsHateNum(int random, int numHate) {
        return random % 10 == numHate || random / 10 == numHate;
    }
    
    // 判斷是否重複
    public static boolean isDuplicate(int[] numbers, int random, int counts) {
        for (int i = 0; i < counts; i++) {
            if (numbers[i] == random) {
                return true;
            }
        }
        return false;
    }
	public static void main(String[] args) {		
		System.out.println("你討厭哪個1~9的整數:");
		// user輸入數字
		Scanner scHate = new Scanner(System.in);
		int numHate = scHate.nextInt();
		
		// 列出可以選擇的號碼
		int counts = 0;
		
		for (int i = 1; i < 50; i++) {
            if (containsHateNum(i, numHate)) {
                continue;
            }

            System.out.print(i + "\t");
            counts++;

            if (counts % 6 == 0) {
                System.out.println();
            }
	     }
		System.out.println("\n可選 " + counts + " 個數字");

        // 隨機抽取 6 個不重複號碼
        int[] randomNum = new int[6];
        counts = 0;
        
        while (counts < randomNum.length) {

            // 1. 產生亂數
            int random = getRandomNum();

            // 2. 排除討厭的數字
            if (containsHateNum(random, numHate)) {
                continue;
            }

            // 3. 檢查是否重複
            if (isDuplicate(randomNum, random, counts)) {
                continue;
            }

            // 4. 符合條件，存入陣列
            randomNum[counts] = random;
            counts++;
        }

        System.out.println("隨機抽出的六個號碼：");
        System.out.println(Arrays.toString(randomNum));

        scHate.close();
    }
}
        
		
//		int random = getRandomNum();
//		boolean isDuplicate = false;
//		
//		// 列出非不喜歡的
//		for (int i = 1; i < 50; i++) {
//			if (numHate == i % 10 || numHate == i / 10) {
//				continue;
//			} 
//			System.out.print(i + "\t");
//			counts++;
//			
//			if (counts % 6 == 0)
//				System.out.println();
//		}
//		System.out.println("可選" + counts +"個數字");
//		
//		// 隨機6個數
//		for (int j = 1;j < randomNum.length; j++ ) {
//			// exclude the hate#
//			if (((j%10) != numHate % 10) && ((j / 10) != numHate / 10) ) {
//				randomNum[j] = (int)(Math.random()*49) + 1;
//				System.out.println(randomNum[j]);
//			}
//			// not dupulicated#
//		}
////		System.out.println(randomNum);//wrong
//		System.out.println(Arrays.toString(randomNum));
//		
//		
//	}
//}
