package week1.day2;

public class IsPrimeNumber {

	public static void main(String[] args) {
		int input=13;
		boolean isPrime=true;
		if (input<=1) {
		isPrime=false;
		}else {
		for(int i=2;i<input;i++) {
		if (input%i==0) {
		isPrime=false;
		break;	
		}
		}
		}
	if (isPrime) {
	   System.out.println("It is a Prime Number");
	}else {
	   System.out.println("It is NOT a Prime Number");
	}

	}

}
