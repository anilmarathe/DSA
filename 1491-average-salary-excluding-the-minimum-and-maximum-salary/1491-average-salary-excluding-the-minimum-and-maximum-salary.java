class Solution {
    public double average(int[] arr) {
       Arrays.sort(arr);
       int small = arr[0];
       int large = arr[arr.length-1];
       int count = 0 ; 
       double sum = 0 ;  
       for(int i=1 ; i<arr.length-1 ; i++){
            if((arr[i]!=small)&&(arr[i]!=large)){
                sum = sum + arr[i];
                count++;
            }
       }    
        double avg = sum / count ; 
        return avg ;
    }
}