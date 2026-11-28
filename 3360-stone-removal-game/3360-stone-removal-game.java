public class Solution {
    public boolean canAliceWin(int n) {
        int required = 10;
        boolean aliceTurn = true;

        while (required >= 1) {
            if (n < required) {
                return !aliceTurn;
            }
            n -= required;
            required--;
            aliceTurn = !aliceTurn;
        }

        return !aliceTurn;
    }
}