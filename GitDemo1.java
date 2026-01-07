
import java.util.*;

class GitDemo1{
	public static void main(String[] h) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter a number ");
		int num = s.nextInt();
		
		if(num %2 == 0)
			System.out.println("It is even number");
		else
			System.out.println("It is odd number");
	}
}
