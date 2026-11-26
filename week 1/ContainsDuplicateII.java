import java.util.HashSet;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> window = new HashSet<>();
        
        for (int i = 0; i < nums.length; i++) {
            // If the current element is already in our window, we found duplicates within distance k
            if (window.contains(nums[i])) {
                return true;
            }
            
            // Add the current element to the window set
            window.add(nums[i]);
            
            // If the window size exceeds k, remove the oldest element (at distance k from current)
            if (window.size() > k) {
                window.remove(nums[i - k]);
            }
        }
        
        return false;
    }
}