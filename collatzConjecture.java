import java.util.Scanner;

public class collatzConjecture {
	public static void main(String[] args) {
		while(true) {	
			Scanner getN = new Scanner(System.in);
			System.out.println("How many numbers would you like to check?");
			long n = getN.nextLong();
		
			long current = 2;
			long check = current;
			for(long i = 0; i <= n - 2; i++) {
				while(check != 1) {
					if((check % 2) == 0) {
						check = check / 2;
					} else {
						check = check * 3;
						check++;
					}
				}
			System.out.println("Success:" + current);
			current++;
			check = current;
			}
		}
	}
}