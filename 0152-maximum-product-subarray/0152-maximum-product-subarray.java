class Solution {
    public int maxProduct(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i=0 ; i<arr.length ; i++){
            int result = 1 ; 
            for(int j= i ; j<arr.length ; j++){
                result = result * arr[j];
                if(result>max){
                max = result ; 
            }
            }
            
        }
        return max ; 
    }
}