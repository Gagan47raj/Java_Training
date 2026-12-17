import java.util.Scanner;

class PatternProblem {

    static void squarePattern(int n)
    {
        for(int i = 1; i<=n; i++)
        {
            for(int j = 1; j <= n; j++)
            {
                if(i == 1 || i == n || j == 1 || j == n)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    static void rectanglePattern(int m, int n)
    {
        int count = 1;
        for(int i = 1; i<=m; i++)
        {
            for(int j = 1; j <= n; j++)
            {
                System.out.print(" "+count++);
            }
            System.out.println();
        }
    }

    static void triangle(int n)
    {
        // int count = 1;
        for(int i = 1; i <= n; i++)
        {
            for(int j = 1; j <= i; j++)
            {
                if((i+j)%2 == 0)
                {
                    System.out.print(1+" ");
                }
                else
                {
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // PatternProblem pp = new PatternProblem();

        // int n = sc.nextInt();
        // squarePattern(n);

        // int m = sc.nextInt();
        // int n = sc.nextInt();
        // rectanglePattern(m, n);

        squarePattern(6);

        sc.close();
    }
}
