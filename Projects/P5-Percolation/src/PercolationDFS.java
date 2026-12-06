import java.util.*;

class PercolationDFS extends PercolationDefault {
    PercolationDFS(int n) {
        super(n);
    }

    @Override
    protected void search(int row, int col) {
        if (!inBounds(row, col) || isFull(row, col) || !isOpen(row, col)) return;
        myGrid[row][col] = FULL;

        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{row, col});

        while (!stack.isEmpty()) {
            int[] popped = stack.pop();
            row = popped[0];
            col = popped[1];

            if (inBounds(row - 1, col) && isOpen(row - 1, col) && !isFull(row - 1, col)) {
                myGrid[row - 1][col] = FULL;
                stack.push(new int[]{row - 1, col});
            }
            if (inBounds(row, col - 1) && isOpen(row, col - 1) && !isFull(row, col - 1)) {
                myGrid[row][col - 1] = FULL;
                stack.push(new int[]{row, col - 1});
            }
            if (inBounds(row, col + 1) && isOpen(row, col + 1) && !isFull(row, col + 1)) {
                myGrid[row][col + 1] = FULL;
                stack.push(new int[]{row, col + 1});
            }
            if (inBounds(row + 1, col) && isOpen(row + 1, col) && !isFull(row + 1, col)) {
                myGrid[row + 1][col] = FULL;
                stack.push(new int[]{row + 1, col});
            }
        };
    }
}