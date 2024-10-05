public class Fibonacci {
	static long[] fibonacciHolder;
	static int count;

	public static void main(String[] args) {
        int n = 2000;
        fibonacciHolder = new long[n+1];
        System.out.println(fibonacci(n));
        System.out.println(count);
	}
	
	public static long fibonacci(int n){
	    count++;
	    if (fibonacciHolder[n] != 0){return fibonacciHolder[n];}
	    if (n == 0){return 0;}
	    if (n == 1){return 1;}       
	    fibonacciHolder[n] = (fibonacci(n-1) + fibonacci(n-2));
	    return fibonacciHolder[n];
	}
}
