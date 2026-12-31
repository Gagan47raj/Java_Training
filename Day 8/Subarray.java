
class Subarray{

    //Print starting and ending index of maximum subarray
    // and print subarray

    //Brute force
    static int maxProfit(int[] prices) {
        
        int maxProfit = Integer.MIN_VALUE;

        for(int i = 0; i < prices.length; i++)
        {
            for(int j = i+1; j < prices.length; j++)
            {
                int currProfit = prices[j] - prices[i];

                maxProfit = Math.max(maxProfit, currProfit);
            }
        }
        return maxProfit;
    }

    static void maxSubArray(int[] nums) {
        
        int maxSum = nums[0];
        int currSum = nums[0];

        int start = -1;
        int end = -1;
        int tempStart = -1;

        for(int i = 1; i < nums.length; i++)
        {
            if(nums[i] > currSum + nums[i])
            {
                currSum = nums[i];
                tempStart = i;
            }
            else
            {
                currSum += nums[i];
            }

            if(currSum > maxSum)
            {
                maxSum = currSum;
                start = tempStart;
                end = i;
            }
        }

        System.out.println("Maximum Sum : "+maxSum);
        System.out.println("Start index : "+start);
        System.out.println("End Index : "+end);

        System.out.println("Subarray : ");
        for(int i = start; i <= end; i++)
        {
            System.out.print(nums[i]+" ");
        }
    }

    public static void main(String[] args) {
        
        int arr[] = {7,1,5,3,6,4};
        System.out.println("Maximum Profit : "+maxProfit(arr));
        // maxSubArray(arr);
    }
}