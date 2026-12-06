public class TrueSpace {
    public long calculateSpace(int[] sizes, int clusterSize) {
        long count = 0;

        for (int size : sizes) {
            count += Math.ceilDiv(size, clusterSize) * (long) clusterSize;
        }

        return count;
    }
}