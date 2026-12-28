class Solution {
    public void merge(int[] arr1, int m, int[] arr2, int n) {
       int arr[] = new int[m+n];

       int left = 0 ; 
       int right = 0 ; 

       for(int i=0 ; i<arr.length ; i++){
        if(left == m){
            arr[i]=arr2[right];
            right++;
        }else if(right == n){
            arr[i] = arr1[left];
            left++;
        }else if(arr1[left]<=arr2[right]){
            arr[i]=arr1[left];
            left++;
        }else{
            arr[i]=arr2[right];
            right++;
        }
       }

        for(int i = 0; i < m+n; i++){
            arr1[i] = arr[i];
        }
    }
}