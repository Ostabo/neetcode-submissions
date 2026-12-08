class Solution {
    public boolean lemonadeChange(int[] bills) {
        if (bills.length <= 0) return true;
        int five = 0;
        int ten = 0;
        int twenty = 0;
        for (int b : bills) {
            int cur = b - 5;

            while (cur - 20 > -1 && twenty > 0) {
cur-=20;
twenty--;
            }
            while (cur - 10 > -1 && ten > 0) {
cur-=10;
ten--;
            }
            while (cur - 5 > -1 && five > 0){
                cur-=5;
                five--;
            }
        
        if (cur != 0) return false;

            if (b == 20) twenty++;
            else if (b == 10)
            ten++;
            else five++;
        }
        return true;
    }
}