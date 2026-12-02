class Solution {
    public int majorityElement(int[] arr) {
        int major = arr.length/2;

        for(int i=0 ; i<arr.length ; i++){
            int count = 1; 
            for(int j=i+1 ; j<arr.length ; j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count>major){
                return arr[i];
            }
        }
        return 0 ; 
    }
}