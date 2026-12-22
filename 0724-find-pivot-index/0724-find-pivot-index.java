class Solution {
    public int pivotIndex(int[] arr) {
        
        for(int i=0 ; i<arr.length ; i++){
            int leftsum = 0 ; 
            int rightsum = 0 ; 
            int temp1 = i;
            int temp2 = i;
            while(temp1>=0){
                leftsum += arr[temp1];
                temp1--;
            }

            while(temp2<arr.length){
                rightsum += arr[temp2];
                temp2++;
            }
            if(leftsum == rightsum){
                return i;
            }
        }
        return -1;
    }
}