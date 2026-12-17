class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int global_area = 0;
        int next_max = 0;
        int p = 0, q;
        boolean flag = false;

        while ((p < n && height[p] == 0) || (p < n - 1 && height[p + 1] > height[p]))
            p++;

        if (p == n)
            return 0;

        q = p + 1;

        int local_area = 0;
        int saved_area = 0;

        while (q < n) {
            if (height[q] >= height[p]) {
                p = q;
                next_max = p;
                global_area += local_area;
                local_area = 0;
                saved_area = 0;
                flag = false;
            }

            local_area += height[p] - height[q];

            if ((p != q && flag == false) ||
                    height[q] > height[next_max]) {
                next_max = q;
                saved_area = local_area;
                flag = true;
            }
            q++;

            if (q == n && flag) {
                global_area += saved_area - (next_max - p) * (height[p] - height[next_max]);
                p = next_max;
                q = p + 1;
                local_area = 0;
                saved_area = 0;
                flag = false;
            }
        }

        return global_area;
    }
}