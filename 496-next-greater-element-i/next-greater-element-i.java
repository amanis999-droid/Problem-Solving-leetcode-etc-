class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] result = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            int j = 0;

            // Find nums1[i] in nums2
            while (j < nums2.length && nums2[j] != nums1[i]) {
                j++;
            }

            // Find the first greater element to its right
            int k = j + 1;
            while (k < nums2.length && nums2[k] <= nums1[i]) {
                k++;
            }

            result[i] = (k < nums2.length) ? nums2[k] : -1;
        }

        return result;
    }
}
