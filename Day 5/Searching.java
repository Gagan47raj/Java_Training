
import java.util.Arrays;


class Searching {

    static void linearSearch(int arr[], int target)
    {

        // {2,5,6,8,1,3,2,5,2}; 2
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == target)
            {
                System.out.println("First Occurence : "+i);
                break;
            }
        }

        // {2,5,6,8,1,3,2,5,2}; 2
        int lastOccurence = -1;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == target)
            {
                lastOccurence = i;
            }
        }
        System.out.println("Last occurence : "+lastOccurence);


        System.out.print("Largest : "); // {2,5,6,8,1,3,2,5,2};
        int largest = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if(largest < arr[i])  
            {
                largest = arr[i];
            }
        }
        System.out.println(largest);

        System.out.print("Smallest : "); // {2,5,6,8,1,3,2,5,2};
        int smallest = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if(smallest > arr[i])  
            {
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }

    //find largest and smallest element in an array

    public static void main(String[] args) {
        
        int arr[] = {2,5,6,8,1,3,2,5,2};

        int target = 2;
        
        linearSearch(arr, target);

        Arrays.sort(arr);

        System.out.println("Largest : "+arr[arr.length-1]);
        System.out.println("Smallest : "+arr[0]);
    }    
}
