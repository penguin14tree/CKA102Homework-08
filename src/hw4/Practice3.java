//有個字串陣列如下 (八大行星):
//{“mercury”, “venus”, “earth”, “mars”, “jupiter”, “saturn”, “uranus”, “neptune”}
//請用程式計算出這陣列裡面共有多少個母音(a, e, i, o, u)
package hw4;

public class Practice3 {
	public static void main(String[] args) {
		String[] planets = {"mercury", "venus", "earth", "mars", "jupiter", "saturn", "uranus", "neptune"};
		int counts = 0;
		
		for (int i = 0;i < planets.length;i++) {
			
			for (int j = 0;j < planets[i].length();j++) {
				char c = planets[i].charAt(j);
				//1.
//				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
//					counts++;
//				} 
				//2.
			    if ("aeiou".indexOf(c) != -1) {
                    counts++;
                }
			
			}
		}
		
		System.out.println("母音總數:" + counts);
	}
}
