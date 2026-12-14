class Solution {
    public void rotate(int[] nums, int k) {
        if(nums.length==1 || k==0){
            return;
        }
        if(k>nums.length){
            k = k%nums.length;
        }
        int left = 0;
        int right = nums.length-1-k;
        int start = right+1;
        while(left<right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
        int end = nums.length-1;
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        int begin = 0;
        int finish = nums.length-1;
        while(begin<finish){
            int temp = nums[begin];
            nums[begin] = nums[finish];
            nums[finish] = temp;
            begin++;
            finish--;
        }
    }
}