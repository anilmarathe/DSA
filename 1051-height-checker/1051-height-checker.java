class Solution {
    public int heightChecker(int[] arr) {
        int temp1[] = arr.clone();

        Arrays.sort(temp1);
        int count = 0 ; 
        for(int i=0 ; i<arr.length ; i++){
            if(arr[i]!=temp1[i]){
                count++;
            }
        }
        return count ; 
    }
}