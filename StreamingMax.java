import java.util.*;

public class StreamingMax {
    public int[] getWindowMax(int[] data, int k) {
        int n = data.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!dq.isEmpty() && dq.peekFirst() < i - k + 1) dq.pollFirst();
            while (!dq.isEmpty() && data[dq.peekLast()] < data[i]) dq.pollLast();
            dq.offerLast(i);
            if (i >= k - 1) result[i - k + 1] = data[dq.peekFirst()];
        }
        return result;
    }
}