//請建立一個字串,經過程式執行後,輸入結果是反過來的
//例如String s = “Hello World”,執行結果即為dlroW olleH
package hw4;

public class Practice2 {

	public static void main(String[] args) {
		String s = "Hello World";
		
		//1.
//		char[] str = new char[s.length()];
//		for (int i = 0; i < s.length(); i++) {
//			str[i] = s.charAt(s.length() - 1 - i);
//		}
		//感覺繞一圈了
//		for (int i = s.length()-1; i >= 0; i--) {
//			str[i] = s.charAt(s.length()-1-i);
//			System.out.println(s.charAt(i));
//		}
//		System.out.println(str);	
		
		//2. ++
//		String result = "";
//		for (int i = s.length() - 1; i >= 0; i--) {
//			result += s.charAt(i);
//		}
//		System.out.println(result);
		
		//3. stringbuilder+append
        StringBuilder result = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            result.append(s.charAt(i));
        }

        System.out.println(result);
		
		//4.
//		System.out.println(new StringBuilder(s).reverse());
	}

}
