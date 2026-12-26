// 請寫一隻程式,能夠亂數產生10個1~1000的整數,
//並寫入一個名為Data.txt的檔案裡 
//(請使用append功能讓每次執行結果都能被保存起來)
package hw7;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

public class Practice2 {
	public static void main(String[] args) {		
			try {
				File file = new File("src/hw7/data.txt"); 
				FileOutputStream fos = new FileOutputStream(file, true);
				BufferedOutputStream bos = new BufferedOutputStream(fos);
				PrintStream ps = new PrintStream(bos);
//				System.out.println(randomNum);
				for (int i = 0; i < 10; i++) {
					int randomNum = (int)((Math.random()*1000) + 1);
					ps.println(randomNum);
				}
				System.out.println("資料已寫入" + file.getName());
				ps.close();
				bos.close();
				fos.close();
			} catch (FileNotFoundException fe) {
				fe.printStackTrace();
			}catch (IOException ie) {
				ie.printStackTrace();
			}
	}
}
