//請設計一個方法為randAvg(),從10個 0~100(含100)的整數亂數中取平均值並印出這10個亂數與平均值,如圖:
package hw5;

public class Practice2 {
	double avg = 0;

	public void randAvg() {
		int sum = 0;
		System.out.println("本次亂數結果");
		for (int i = 0; i < 10; i++) {
			int random = (int) (Math.random() * 101);
			System.out.print(random + " ");
			sum += random;
		}
		System.out.println();
		System.out.println("平均： " + (sum / 10));
	}

	public static void main(String[] args) {
		Practice2 pr = new Practice2();
		pr.randAvg();
	}

}
