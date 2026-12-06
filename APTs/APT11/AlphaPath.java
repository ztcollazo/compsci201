public class AlphaPath {
    public String hasPath(String[] maze) {
        if (maze.length == 0 || maze[0].length() == 0) return "NO";
        
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length(); j++) {
                if (helper(maze, i, j, 'A')) return "YES";
            }
        }

        return "NO";
    }

    public boolean helper(String[] maze, int row, int col, char start) {
        if (maze[row].charAt(col) == start) {
            if (start == 'Z') return true;
            if (row - 1 >= 0 && helper(maze, row - 1, col, (char)(start + 1))) return true;
            if (col - 1 >= 0 && helper(maze, row, col - 1, (char)(start + 1))) return true;
            if (col + 1 < maze[row].length() && helper(maze, row, col + 1, (char)(start + 1))) return true;
            if (row + 1 < maze.length && helper(maze, row + 1, col, (char)(start + 1))) return true;
        }

        return false;
    }
} 