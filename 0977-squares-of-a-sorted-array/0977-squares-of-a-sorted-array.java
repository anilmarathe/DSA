class Solution {
    public int[] sortedSquares(int[] arr) {
        for(int i=0 ; i<arr.length ; i++){
            int square = arr[i]*arr[i];
            arr[i] = square ; 
        }

        for(int i=0 ; i<arr.length-1 ; i++){
            for(int j=i+1 ; j<arr.length ; j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp; 
                }
            }
        }

        return arr;
    }
}