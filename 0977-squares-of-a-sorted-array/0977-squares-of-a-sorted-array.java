class Solution {
    public int[] sortedSquares(int[] arr) {
        for(int i=0 ; i<arr.length ; i++){
            int square = arr[i]*arr[i];
            arr[i] = square ; 
        }

       Arrays.sort(arr);

        return arr;
    }
}