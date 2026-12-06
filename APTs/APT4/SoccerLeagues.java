import java.util.Arrays;

public class SoccerLeagues {
    public int[] points(String[] matches) {
        int[] pts = new int[matches.length];
        Arrays.fill(pts, 0);

        for (int i = 0; i < matches.length; i++) {
            char[] chars = matches[i].toCharArray();
            for (int j = 0; j < chars.length; j++) {
                if (chars[j] == 'W') {
                    pts[i] += 3;
                } else if (chars[j] == 'D') {
                    pts[i]++;
                    pts[j]++;
                } else if (chars[j] == 'L') {
                    pts[j] += 3;
                }
            }
        }

        return pts;
    }
}