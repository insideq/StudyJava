public class Main {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
        int fib4 = fib(4);
        System.out.printf("4 число Фибоначчи = %d\n", fib4);

        int fib3 = fib2(4);
        System.out.printf("4 число Фибоначчи = %d\n", fib3);

    }

    static int fib(int n) {

        if (n == 0 || n == 1) return n;

        return fib(n - 1) + fib(n - 2);
    }

    static int fib2(int n)
    {
        int result = 0;
        int b = 1;
        int tmp;

        for (int i = 0; i < n; i++){

            tmp = result;
            result = b;
            b += tmp;
        }

        return result;
    }
}