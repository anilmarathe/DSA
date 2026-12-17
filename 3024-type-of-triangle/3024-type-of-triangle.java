
class Solution {
    public String triangleType(int[] arr) {
        String result;

        if ((arr[0] + arr[1] <= arr[2]) ||
            (arr[1] + arr[2] <= arr[0]) ||
            (arr[2] + arr[0] <= arr[1])) {
            result = "none";

        } else if ((arr[0] == arr[1]) && (arr[0] == arr[2])) {
            result = "equilateral";

        } else if ((arr[0] == arr[1]) ||
                   (arr[1] == arr[2]) ||
                   (arr[0] == arr[2])) {
            result = "isosceles";

        } else {
            result = "scalene";
        }

        return result;
    }
}
