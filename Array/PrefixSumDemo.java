

public class PrefixSumDemo{
    static void printPrefixSum(int[] nums){
        int prefixSum[] = new int[nums.length];
        
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            prefixSum[i] = sum;
        }
        for(int x : prefixSum){
            System.out.print(x + ", ");
        }

    }


    public static void main(String[] args) {
        int nums[] = {1,2,3,-3,1,1,1,4,2,-3};
        printPrefixSum(nums);
    }
}