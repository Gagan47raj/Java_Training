

class SlidingWindowVariable{

    static int slidingWindowV(int arr[], int target)
    {
        int left = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;

        for(int right = 0; right < arr.length; right++)
        {
            sum += arr[right]; // right for expanding 

            while(sum >= target) // shrink window if sum is greater or equal
            {
                int currLength = right - left + 1; // find length of satisfied window
                minLength = Math.min(minLength, currLength); // update window size

                sum -= arr[left]; // subtract left so that we can shrink
                left++; // shrinking
            }
        }
        return minLength;
    }
    public static void main(String args[])
    {
        int arr[] = {2, 3, 1, 2, 4, 3};
        int target = 7;
        System.out.println(slidingWindowV(arr, target));
    }
}