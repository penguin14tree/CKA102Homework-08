//請寫一個程式讀取這個Sample.txt檔案,並輸出以下訊息:
//Sample.txt檔案共有xxx個位元組,yyy個字元,zzz列資料

package hw7;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Practice1 {
	public static void main (String[] args) {
		File file = new File("src/hw7/Sample.txt");
//		System.out.println("目前工作目錄：" + System.getProperty("user.dir"));
//		System.out.println("實際搜尋路徑：" + file.getAbsolutePath());
//		System.out.println("檔案是否存在：" + file.exists());
		
		long byteCount = file.length();;
		int charCount = 0;
		int lineCount = 0;
		try {
			//3. high-level with readline
			String str;
			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			
			while ((str = br.readLine()) != null ){
//				System.out.println(str);
//				System.out.println(str.length());//one line's length
				charCount += str.length();
				lineCount++;
			}
			System.out.println(file.getName() + "檔案共有" + byteCount + "個位元組，" + charCount + "個字元，" + lineCount + "列資料");
			
			br.close();
			fr.close();
			
		} catch (FileNotFoundException fe) {
			fe.printStackTrace();
		}  catch (IOException ie) {
			ie.printStackTrace();
		} 
	}
	

	
	// teacher
//	public static void main(String[] args) {
//		File file = new File("src/hw7/Sample.txt");
//		FileInputStream fis = null;
//		FileReader fr = null;
//		BufferedReader br = null;
//		int byteCount = 0, charCount = 0, lineCount = 0, charCount2 = 0;
//		try {
//			fis = new FileInputStream(file);
//			byteCount = fis.available();
//
//			// 此操作會連同"無法顯示的字元(如換行符號等控制用字元)也讀取到"
//			fr = new FileReader(file);
//			while (fr.read() != -1)
//				charCount++;
//
//			// 只針對"可顯示字元"計次
//			String data;
//			br = new BufferedReader(new FileReader(file));
//			while ((data = br.readLine()) != null) {
//				charCount2 += data.length();
//				lineCount++;
//			}
//			System.out.println(
//					file.getName() + "共有" + byteCount + "個位元組，" + charCount + "個字元(含無法顯示字元)，" + lineCount + "行");
//			
//			System.out.println("可顯示字元數為" + charCount2 +"個");
//			
//		} catch (FileNotFoundException fe) {
//			fe.printStackTrace();
//		} catch (IOException ie) {
//			ie.printStackTrace();
//		} finally {
//			if (br != null) {
//				try {
//					br.close();
//				} catch (IOException ie) {
//					ie.printStackTrace();
//				}
//			}
//
//			if (fr != null) {
//				try {
//					fr.close();
//				} catch (IOException ie) {
//					ie.printStackTrace();
//				}
//			}
//
//			if (fis != null) {
//				try {
//					fis.close();
//				} catch (IOException ie) {
//					ie.printStackTrace();
//				}
//			}
//		}
//
//	}

}
