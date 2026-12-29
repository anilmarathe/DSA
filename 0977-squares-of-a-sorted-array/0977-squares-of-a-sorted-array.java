class Solution {
    public int[] sortedSquares(int[] arr) {
        int pos = 0 ; 
        int neg = 0 ; 
        for(int i=0 ; i<arr.length  ; i++){
            if(arr[i]>=0){
                pos++;
            }else{
                neg++;
            }
        }

        int posarr[] = new int[pos];
        int negarr[] = new int[neg];

        int left = 0 ;
        int right = 0 ; 

        for(int i=0 ; i<arr.length ; i++){
            if(arr[i]>=0){
                posarr[left] = arr[i]*arr[i];
                left++;
            }
            else{
                negarr[right] = arr[i]*arr[i];
                right++;
            }
        }

        int left1 = 0 ; 
        int right1 = negarr.length-1;

        while(left1<right1){
            int temp = negarr[left1];
            negarr[left1] = negarr[right1];
            negarr[right1] = temp;
            left1++;
            right1--;
        }

        int ans[] = new int[pos+neg];
        int left2 = 0 ; 
        int right2 = 0 ; 

        for(int i=0 ; i<ans.length ; i++){
            if(left2 == negarr.length){
                ans[i] = posarr[right2];
                right2++;
            }else if(right2 == posarr.length){
                ans[i] = negarr[left2];
                left2++;
            }else if(negarr[left2]<posarr[right2]){
                ans[i] = negarr[left2];
                left2++;
            }else{
                ans[i] = posarr[right2];
                right2++;
            }
        }

        return ans;
    }
}