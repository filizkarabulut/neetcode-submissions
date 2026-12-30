class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        boolean check = false;
        while(!check) {
            int sum = numbers[left] + numbers[right];
            if (sum>target) {
                right--;
            } else if (sum<target) {
                left++;
            } else {
                check = true;
            }
        }
        return new int[] {left+1, right+1};
    }
}
