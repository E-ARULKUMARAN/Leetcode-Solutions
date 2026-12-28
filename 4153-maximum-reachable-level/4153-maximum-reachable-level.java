class Solution{
    public int maxLevel(int x, int fastRate, int slowRate, int t) {

        while (x < 100) {

            int requiredTime;

            if (x < 70) {
                requiredTime = fastRate;
            } else {
                requiredTime = slowRate;
            }

            if (t < requiredTime) {
                break;
            }

            t -= requiredTime;
            x++;
        }

        return x;
    }
}