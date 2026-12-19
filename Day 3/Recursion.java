


class Recursion{

    static void counting(int n)
    {
        // base case
        if(n == 0) return;

        // recursive case
        counting(n-1);

        System.out.println(n+" ");
    }

    static int fact(int n)
    {
        //base case
        if(n == 1) return 1;

        //recursive case
        return n * fact(n-1);
    }


    static void fibnocci_series_iteration(int n)
    {
        int a = 0, b = 1;

        for(int i = 0; i <= n; i++)
        {
            System.out.print(a+" ");
            int next = a+b;
            a = b;
            b = next;
        }
    }

    static int fib(int n)
    {
        //base case
        if(n == 1 || n == 0) return n; 

        return fib(n-1) + fib(n-2);
    }

    public static void main(String[] args) {
        
        int n = 5;

        // fibnocci_series_iteration(n);

        // System.out.println(fact(n));
        // counting(n);

        for(int i = 0; i <=n; i++)
        {
            System.out.print(fib(i)+" ");
        }
    }
}