class Solution {
    public int numIdenticalPairs(int[] arr) {
        int fre[] = new int[101];
        int count =0 ; 

        for(int i=0 ; i<arr.length ; i++){
            int num = arr[i];

            count = count + fre[num];

            fre[num]++;
        }

        return count;

    }
}