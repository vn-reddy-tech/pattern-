package patterns;

public class HalfDiamandNumbers {

	public static void main(String[] args) {
		char n = 'A';
		for(int i = 1; i <= 4; i++, n++) {
			for(int j = 1; j <= i; j++) {
				System.out.print(n);
			}
			System.out.println();
		}
		
		char b = 'C';
		for(int i = 3; i >= 1; i--,b--) {
			for(int j = 1; j <= i; j++) {
				System.out.print(b);
			}
			System.out.println();
		}
	}
	
}
