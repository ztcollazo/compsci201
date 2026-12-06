public class PercolationUF implements IPercolate {
    private IUnionFind myFinder;
    private int size;
    private boolean[][] myGrid;
    private final int VTOP;
    private final int VBOTTOM;
    private int myOpenCount;

    PercolationUF(IUnionFind ufObject, int n){
        size = n;
        myFinder = ufObject;
        VTOP = n * n;
        VBOTTOM = n * n + 1;
        myGrid = new boolean[n][n];
        myOpenCount = 0;
        ufObject.initialize(n * n + 2);
    }

    @Override
    public void open(int row, int col) {
        if (!inBounds(row, col)) throw new IndexOutOfBoundsException();
        if (isOpen(row, col)) return;
        myGrid[row][col] = true;

        if (row == 0) {
            myFinder.union(VTOP, row * size + col);
        } else if (isOpen(row - 1, col)) {
            myFinder.union((row - 1) * size + col, row * size + col);
        }
        if (col > 0 && isOpen(row, col - 1)) {
            myFinder.union(row * size + (col - 1), row * size + col);
        }
        if (col < size - 1 && isOpen(row, col + 1)) {
            myFinder.union(row * size + (col + 1), row * size + col);
        }
        if (row == size - 1) {
            myFinder.union(VBOTTOM, row * size + col);
        } else if (isOpen(row + 1, col)) {
            myFinder.union((row + 1) * size + col, row * size + col);
        }
    }

    @Override
    public boolean isOpen(int row, int col) {
        if (!inBounds(row, col)) throw new IndexOutOfBoundsException();
        return myGrid[row][col];
    }

    @Override
    public boolean isFull(int row, int col) {
        if (!inBounds(row, col)) throw new IndexOutOfBoundsException();
        return myFinder.connected(VTOP, row * size + col);
    }

    @Override
    public boolean percolates() {
        return myFinder.connected(VTOP, VBOTTOM);
    }

    @Override
    public int numberOfOpenSites() {
        return myOpenCount;
    }

    private boolean inBounds(int row, int col) {
        return row >= 0 && col >= 0 && row < size && col < size;
    }
}
