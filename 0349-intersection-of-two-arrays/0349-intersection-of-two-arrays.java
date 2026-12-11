
class Solution {
    public int[] intersection(int[] arr1, int[] arr2) {

        int result[] = new int[arr1.length];
        int k = 0;

        for(int i = 0; i < arr1.length; i++) {

            boolean found = false;

            for(int j = 0; j < arr2.length; j++) {

                if(arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }

            if(found) {
                boolean duplicate = false;

                for(int p = 0; p < k; p++) {
                    if(result[p] == arr1[i]) {
                        duplicate = true;
                        break;
                    }
                }

                if(!duplicate) {
                    result[k] = arr1[i];
                    k++;
                }
            }
        }

        return Arrays.copyOf(result, k);
    }
}
