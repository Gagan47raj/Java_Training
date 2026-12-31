
class PrefixSum{

    static int rangeQuery(int arr[], int left, int right)
    {
        int sum = 0;
        for(int i = left; i <= right; i++)
        {
            sum += arr[i];
        }
        return sum;
    }

    static int prefixSumRangeQuery(int prefix[], int left, int right)
    {
        int sum = 0;

        if(left == 0)
        {
            return prefix[right];
        }
        else
        {
            sum = prefix[right] - prefix[left - 1];
        }
        return sum;
    }
    public static void main(String[] args) {
        
        int arr[] = {1,2,3,4,5};

        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];

        for(int i = 1; i < prefix.length; i++)
        {
            prefix[i] = prefix[i-1] + arr[i];
        }
        // {1,2,3,4,5} = (1,3), (2,4)
        // {1,3,6,10,15} = prefix[3] - prefix[(1-1)] = 

        System.out.println(prefixSumRangeQuery(prefix, 1, 3));
        System.out.println(prefixSumRangeQuery(prefix, 2, 4));
        System.out.println(prefixSumRangeQuery(prefix, 3, 4));

        // System.out.println(rangeQuery(arr, 0, 3));
        // System.out.println(rangeQuery(arr, 1, 3));
        // System.out.println(rangeQuery(arr, 0, 4));

        // find sum of range queries 
        // what if user ask sum of 
        // (0,3) , (1,3), (0,4)
        
    }
}