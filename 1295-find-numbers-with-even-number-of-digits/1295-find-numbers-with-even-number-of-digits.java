
class Solution {
    public int findNumbers(int[] arr) {
        int even = 0 ;

        for(int i=0 ; i<arr.length ; i++){
            int value = arr[i];
            int count = 0 ; 

            while(value !=0){
                count++; 
                value = value / 10;
            }

            if(count%2==0){
                even++;
            }
        }

        return even ; 

    }
}
