class Solution {
    public void moveZeroes(int[] arr) {
        int left = 0 ;
        int right = left+1; 

        while(right < arr.length){
            if(arr[left]==0 && arr[right]!=0){
                int temp =arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
                left++;
                right++;
            }else if(arr[left]==0 && arr[right]==0){
                right++;
            }else if(arr[left]!=0 && arr[right]!=0){
                left++;
                right++;
            }else if(arr[left]!=0 && arr[right]==0){
                left++;
            }
        }
    }
} 