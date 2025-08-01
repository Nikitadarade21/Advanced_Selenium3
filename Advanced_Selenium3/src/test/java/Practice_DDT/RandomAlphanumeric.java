package Practice_DDT;

import java.util.Random;

public class RandomAlphanumeric {

	public static void main(String[] args) {
		
		int n=5;
		Random rand = new Random();
		int ranNo=rand.nextInt();
		
		String Alphnum="ABCDEFGHIJKLMNO123456789abcdkjfdnkdfjngk";
		StringBuilder sb = new StringBuilder();
		
		for (int i = 1; i <= n; i++) {
			int index=(int) (Alphnum.length()*Math.random());
			sb.append(Alphnum.charAt(index));
		}
		System.out.println(sb);

	}

}
