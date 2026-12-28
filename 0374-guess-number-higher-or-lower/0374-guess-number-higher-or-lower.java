
public class Solution extends GuessGame {
    public int guessNumber(int n) {

        int first = 1, last = n;

        while (first <= last) {

            int mid = first + (last - first) / 2;

            int ans = guess(mid);

            if (ans == 0) {
                return mid;
            }
            else if (ans == -1) {
                last = mid - 1;
            }
            else {
                first = mid + 1;
            }
        }

        return -1;
    }
}
