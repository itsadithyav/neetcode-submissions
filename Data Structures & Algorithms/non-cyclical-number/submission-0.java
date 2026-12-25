class Solution {
    public boolean isHappy(int n) {
        int sumOfCycInt = n;
        Set<Integer> set = new HashSet<>();

        while (true) {
            sumOfCycInt = digitExtractionAndSquaring(sumOfCycInt);

                if (sumOfCycInt == 1) return true;

            if (!set.add(sumOfCycInt))
                return false;
        }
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
