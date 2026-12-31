
class Array2D {

    static void display(int arr[][])
    {
        // int sum = 0;
        for(int i = 0; i < arr.length ; i++)
        {
        //    if(i%2 == 0) // when row is even then actual order
        //    {
             for(int j = 0; j < arr[0].length; j++)
             {
                System.out.print(arr[i][j]+" ");
             }
        //    }
        //    else // otherwise reverse order
        //    {
        //     for(int j = arr[0].length - 1; j >= 0; j--)
        //      {
        //         System.out.print(arr[i][j]+" ");
        //      }
        //    }
           System.out.println();
        }
        // System.out.println("Sum of all matrix elements : "+sum);
    }

    static void displayDiagonal(int mat[][])
    {
        // print only unique element
        for(int i = 0; i < mat.length; i++)
        {
            System.out.print(mat[i][i]+" ");
        }
        System.out.println();
        for(int i = 0; i < mat.length; i++)
        {
            System.out.print(mat[i][mat.length - 1 - i]+" ");
        }
    }

    static void transpose(int mat[][]){
        for(int i = 0; i < mat.length; i++)
        {
            for(int j = i+1; j < mat[0].length; j++)
            {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
    }

        static int[][] flipAndInvertImage(int[][] image) {
        
        

        for(int i = 0; i < image.length; i++)
        {

            int left = 0;
            int right = image.length - 1;

            while(left < right)
            {
                int temp = image[i][left];
                image[i][left] = image[i][right];
                image[i][right] = temp;
                left++;
                right--;
            }
        }

        // now convert 0 -> 1 and 1 -> 0

        for(int i = 0; i < image.length; i++)
        {
            for(int j = 0; j < image.length; j++)
            {
                if(image[i][j] == 0)
                {
                    image[i][j] = 1;
                }
                else
                {
                    image[i][j] = 0;
                }
            }
        }

        return image;
    }

    public static void main(String args[])
    {
        //1D array : question based on 1D array

        //2D array :
        // contains elements in table order 
        // row and column order

        //declaration
        // data_type arryName[][] = new data_type[row][column];
        // int mat[][] = new int[3][4];

        //

        // for(int i = 0; i < 3; i++) // will point rows
        // {
        //     System.out.println("Row : "+(i+1));
        //     for(int j = 0; j < 4; j++) // will point column
        //     {
        //         System.out.println("Index : "+i+" "+j);
        //         mat[i][j] = sc.nextInt();
        //     }
        // }


        // Create 2d matrix of 4x4 
        // take user input for each index

        //print matrix in reverse order
        //sum of all matrix element

        // int mat[][] = new int[4][4];

        // Scanner sc = new Scanner(System.in);

        // for(int i = 0; i < mat.length; i++)
        // {
        //     System.out.println("Row : "+i);
        //     for(int j = 0; j < mat[0].length; j++)
        //     {
        //         System.out.println("Index "+i+" "+j+" : ");
        //         mat[i][j] = sc.nextInt();
        //     }
        // }


        //given a matrix
        // print in snake order

        // int mat[][] = {
        //     {1,2,3},
        //     {4,5,6},
        //     {7,8,9}
        // };


        // create 3x3 matrix
        // and print diagonal element(both left and right) of matrix
        // using single for loop

        // display(mat);
        // displayDiagonal(mat);
        //initialization
        // int mat[][] = {
        //     {1,2,3,4},
        //     {5,6,7,8},
        //     {9,10,11,12}
        // };


        //Matrix transformation
        //1. matrix transpose
        int mat[][] = {
            {1,1,0,0},
            {1,0,0,1},
            {0,1,1,1},
            {1,0,1,0}
        };

        System.out.println("Before Transpose : ");
        display(mat);
        flipAndInvertImage(mat);
        System.out.println("After Transpose : ");
        display(mat);
        
        
    }
}
