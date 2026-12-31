
class SlidingWindow{

    static int fixedWindow(int arr[], int k)
    {
        int left = 0; 
        // to decrease the size of window
        // when condition reached so that we can entertain new elements
        int sum = 0;
        int maxSum = 0;

        for(int right = 0; right < arr.length; right++)
        {
            // right : to add new element in sliding window to fullfill
            // some condition
            sum += arr[right];

            if((right - left + 1) == k) // to check window size 
            {
                maxSum = Math.max(sum,maxSum); 

                sum -= arr[left]; // to remove left element from sum
                // store element when window size reached
                left++; // move left by one so that we can add new 
                // elements
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
       int arr[] = {1, 4, 2, 10, 23, 3, 1, 0, 20};
       int k = 4;

       System.out.println(fixedWindow(arr, k));
    }
}