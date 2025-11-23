public class FenwickTree {
    private int[] bit; // The Binary Indexed Tree array
    private int n;     // Size of the array

    // Constructor to initialize the tree with size n
    public FenwickTree(int n) {
        this.n = n;
        // 1-based indexing, so size is n + 1
        this.bit = new int[n + 1];
    }

    // Adds 'val' to the element at 'id'
    // This is the 'update' function from the video
    public void update(int id, int val) {
        while (id <= n) {
            bit[id] += val;
            id += (id & -id); // Move to the next node covering this range
        }
    }

    // Returns the prefix sum from index 1 to 'id'
    public int query(int id) {
        int ans = 0;
        while (id > 0) {
            ans += bit[id];
            id -= (id & -id);
        }
        return ans;
    }
}