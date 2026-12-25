class Solution {
    public boolean isHappy(int n) {
        if (n == 1)
            return true;

        int m = n;
        int o = n;

        do {
            m = digitExtractionAndSquaring(m);
            o = digitExtractionAndSquaring(digitExtractionAndSquaring(o));
        } while ( m != o);   
        return o == 1;
        
    }

    public int digitExtractionAndSquaring(int d) {
        int sum = 0;
        while (d > 0) {
            int current = d % 10;
            sum += current * current;
            d /= 10;
        }
        return sum;
    }
}
