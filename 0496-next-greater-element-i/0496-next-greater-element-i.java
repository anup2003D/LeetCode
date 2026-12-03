class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> ht = new HashMap<>();
        
        for(int i=0; i<nums2.length; i++){
            for(int j=i+1; j<nums2.length; j++){
                if(nums2[j]>nums2[i]){
                    ht.put(nums2[i], nums2[j]);
                    break;
                }
                else if(i == nums2.length-1){
                    ht.put(nums2[i], -1);
                }
                else{
                    ht.put(nums2[i], -1);
                }
            }
        }
        int[] ans = new int[nums1.length];
        int x=0;
        for(int i=0; i<ans.length; i++){
            ans[i] = ht.getOrDefault(nums1[i], -1);
        }

        return ans;
    }
}




// class Solution {
//     public int[] nextGreaterElement(int[] nums1, int[] nums2) {
//         for(int i=0; i<nums1.length; i++){
//             int ans = -1;
//             for(int j=0; j<nums2.length; j++){
//                 if(nums1[i] == nums2[j]){
//                     for(int k=j+1; k<nums2.length; k++){
//                         if(nums2[k] > nums2[j]){
//                             ans = nums2[k];
//                             break;
//                         }
//                     }
//                     break;
//                 }
//             }
//             nums1[i] = ans;
//         }
//         return nums1;
//     }
// }