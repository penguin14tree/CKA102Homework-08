//身為程式設計師的你,收到一個任務,要幫系統的註冊新增驗證碼的功能,請設計一個方法
//genAuthCode(),當呼叫此方法時,會回傳一個8位數的驗證碼,此驗證碼內容包含了英文大小寫
//與數字的亂數組合,如圖:
package hw5;

public class Practice5 {
	public String genAuthCode(){
		String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
//		String code = "";
		StringBuilder code = new StringBuilder();
		for (int i = 0; i < 8;i++) {
			int index = (int)(Math.random()*62);
//			code += chars.charAt(index);
			code.append(chars.charAt(index));
		}
		return code.toString();
		
	}
	// t
//	public void genAuthCode() {
//		String aCode = "";
//		for(int i = 1; i <= 8; i++) {
//			int condition = (int)(Math.random() * 3);
//			switch(condition) {
//			case 0:
//				int result1 = (int)(Math.random() * 26) + 65;
//				aCode += (char)result1;
//				break;
//			case 1:
//				int result2 = (int)(Math.random() * 26) + 97;
//				aCode += (char)result2;
//				break;
//			case 2:
//				int result3 = (int)(Math.random() * 10);
//				aCode += result3;
//				break;
//			}
//			
//		}
//		
//		System.out.println(aCode);
//		
//	}
	public static void main(String[] args) {
		Practice5 pr5 = new Practice5();
		System.out.println("本次隨機產生驗證碼");
		System.out.println(pr5.genAuthCode());
	}
	
	
	
		
		
}
