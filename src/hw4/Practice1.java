//有個一維陣列如下:
//{29, 100, 39, 41, 50, 8, 66, 77, 95, 15}
//請寫出一隻程式能輸出此陣列所有元素的平均值與大於平均值的元素
package hw4;
import java.util.Arrays;
public class Practice1 {
	public static void main(String[] args) {
		int[] array = {29, 100, 39, 41, 50, 8, 66, 77, 95, 15};
		int sum = 0;
		double avg = 0;
		int addlength = 0;
		
		//sum
		for (int i = 0; i < array.length; i++) {
			sum += array[i];		
		}
		//avg
		avg = (double) sum / array.length;
		
		for (int j = 0; j < array.length; j++) {
			if (array[j]>avg) {
				addlength++;
			}
		}
//		System.out.println(addlength);//4
		
		// new array and put elements in
		int[] greaterThanAvg = new int[addlength];
		int greaterIndex = 0;
		for (int k = 0; k < array.length; k++) {
			if (array[k] > avg) {
				greaterThanAvg[greaterIndex] = array[k];
//				System.out.println(array[k]);
				greaterIndex++;
			}
		}
		System.out.println("Avg:" + avg);
		System.out.println("Greater than avg:" + Arrays.toString(greaterThanAvg));
	
	}
}