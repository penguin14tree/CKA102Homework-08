//請從無到有試著完成一個方法名為copyFile,這個方法有兩個參數。
//呼叫此方法時,第一個參數所代表的檔案會複製到第二個參數代表的檔案

package hw7;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Practice3 {
	
	public File copyFile(File sourceFile, File cpFile) throws IOException {

		try( BufferedInputStream bis =
                new BufferedInputStream(new FileInputStream(sourceFile));

            BufferedOutputStream bos =
                new BufferedOutputStream(new FileOutputStream(cpFile))
        ){
			//改一次讀一批
			byte[] bytebuffer = new byte[8192];
			int length;
			while ((length = bis.read(bytebuffer)) != -1) {
				bos.write(bytebuffer, 0, length);
			}
		}
		
		return cpFile;
	}
	
	public static void main(String[] args) {
		Practice3 obj = new Practice3();
		File sourceFile = new File("src/hw7/source.txt");
		File cpFile = new File("src/hw7/copy.txt");
		
		try {
			File result = obj.copyFile(sourceFile,cpFile);
			System.out.println("success:" + result.getAbsolutePath());
		} catch(IOException ie) {
			ie.printStackTrace();
		}
	}

}
