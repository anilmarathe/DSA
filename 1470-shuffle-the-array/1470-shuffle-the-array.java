class Solution {
    public int[] shuffle(int[] arr, int n) {
        int arr1[] = new int [n];
        int arr2[] = new int [n];
     
        for(int i=0 ; i<n ; i++){
            arr1[i] = arr[i];
            arr2[i] = arr[n+i];
        }

        int left = 0 ; 
        int right = 0 ; 

        int ans[] = new int[arr.length];
    
        for(int i=0 ; i<ans.length ; i++){
            if(i%2==0){
                ans[i] = arr1[left];
                left++;
            }else{
                ans[i] = arr2[right];
                right++;
            }
        }

        return ans;


    }
}