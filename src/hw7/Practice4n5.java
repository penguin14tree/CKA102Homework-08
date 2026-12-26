//請寫一支程式,利用老師提供的Dog與Cat類別分別產生兩個物件,寫到C:\data\Object.ser裡。
//注意物件寫入需注意的事項,若C:\內沒有data資料夾,請用程式新增這個資料夾
package hw7;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Practice4n5 {
	public static void main(String[] args) {
		File dir = new File("C:\\data");
		
		if (!dir.exists()){
			dir.mkdirs();
		}
		File file = new File(dir, "Object.ser");
		
		Dog dog = new Dog("Puppy");
		Cat cat = new Cat("Kitty");
		Object[] objAnimal = {dog, cat};
		
		// 寫入by writeObject? ObjOutput 從java pg. 輸出物件
		try (
			FileOutputStream fos = new FileOutputStream(file);//傳入File type
			ObjectOutputStream oos = new ObjectOutputStream(fos);//傳入FileinputStream type
		) {
			for (int i = 0; i < objAnimal.length; i++) {
				oos.writeObject(objAnimal[i]);//Write the specified object to the ObjectOutputStream
			}
		} catch (FileNotFoundException fe){//fos
			fe.printStackTrace();
		} catch (IOException ie) {
			ie.printStackTrace();
		}
//		finally {
//		    if (oos != null) {
//		        try {
//		            oos.close();
//		        } catch (IOException ie) {
//		            ie.printStackTrace();
//		        }
//		    }
//			if (fos != null) {
//				try {
//					fos.close();
//				} catch (IOException ie) {
//					ie.printStackTrace();
//				}
//			}
//		}
		
		// input
		try(
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file)); 
		){	
			while (true) {
				try {
					((Speakable)ois.readObject()).speak();
				} catch (ClassNotFoundException ce) {//readObject()
					ce.printStackTrace();
					break;
				} catch(EOFException ee) {
					System.out.println("End Of File");
					break;
				} catch(IOException ie) {
					ie.printStackTrace();
					break;//抓到IOException就退出
				}
			}
		}catch(IOException ie) {//ois, close()
			ie.printStackTrace();
		}
		
	}
}
