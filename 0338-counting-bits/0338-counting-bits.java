class Solution {
    public int[] countBits(int n) {
        
        int ans[] = new int[n + 1];

        for(int i = 1; i <= n; i++)
        {
            ans[i] = ans[i >> 1] + (i & 1);
            // ans[i] = ans[i & (i - 1)] + 1;
            // ans[i] = ans[i / 2] + (i % 2);
        }
        return ans;

        // int ans[] = new int[n + 1];

        // for(int i = 0; i <= n; i++)
        // {
        //     int x = i;
        //     int count = 0;

        //     while(x != 0)
        //     {
        //         x = x & (x - 1);
        //         count++;
        //     }
        //     ans[i] = count;
        // }
        // return ans;
    }
}