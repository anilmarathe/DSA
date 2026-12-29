class Solution {
    public int[] smallerNumbersThanCurrent(int[] arr) {
        int ans[] = new int [arr.length];

        for(int i=0 ; i<ans.length ; i++){
            int count =0;
            int num = arr[i];
            for(int j=0 ; j<arr.length ; j++){
                if(arr[j]<num){
                    count++;
                }
            }
            ans[i] = count ; 
        }

        return ans;

    }
}