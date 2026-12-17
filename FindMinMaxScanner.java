import java.util.Scanner;

public class FindMinMaxScanner {

	public static void main(String[] args) {

		
		// a = 10
		// b = 5
		// c = 4
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter a");
		int a = sc.nextInt();
		
		System.out.println("enter b");
		int b = sc.nextInt();
		
		System.out.println("enter c");
		int c = sc.nextInt();
		
if(a>b && a>c) {
	System.out.println("max-->" + a);
}

if(b>a && b>c) {
    System.out.println("max-->" + b);
}

if(c>a && c>b) {
	System.out.println("max-->" + c);
}


}
}