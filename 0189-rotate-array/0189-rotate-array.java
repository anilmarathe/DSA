class Solution {
    public void rotate(int[] arr, int k) {
        int n = arr.length;

        if(n == 0) return;
        k = k % n;

        int left = 0;
        int right = n-1;

        while(left<right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

        int left1 = 0;
        int right1 = k-1;

        while(left1<right1){
            int temp = arr[left1];
            arr[left1] = arr[right1];
            arr[right1] = temp;
            left1++;
            right1--;
        }

        int left2 = k;
        int right2 = n-1;

        while(left2<right2){
            int temp = arr[left2];
            arr[left2]=arr[right2];
            arr[right2]=temp;
            left2++;
            right2--;
        }
    }
}