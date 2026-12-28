import java.util.ArrayList;
import java.util.List;

public class CorporateFlightBooking {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] diff = new int[n + 2];

        for (int[] booking : bookings) {
            int first = booking[0];
            int last = booking[1];
            int seats = booking[2];
            diff[first] += seats;
            diff[last + 1] -= seats;
        }

        int[] result = new int[n];
        int curr = 0;
        for (int i = 1; i <= n; i++) {
            curr += diff[i];
            result[i - 1] = curr;
        }

        return result;
    }
}
