class Pair {
    int c;
    int r;

    Pair(int r, int c) {
        this.r = r;
        this.c = c;
    }
}

class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int count = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (!visited[r][c] && grid[r][c] == '1') {
                    count++;
                    bfs(grid, visited, r, c);
                }
            }
        }
        return count;
    }

    public void bfs(char[][] grid, boolean[][] visited, int r, int c) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(r, c));
        visited[r][c] = true;
        while (!q.isEmpty()) {
            Pair p = q.remove();
            if (p.r > 0 && !visited[p.r - 1][p.c] && grid[p.r - 1][p.c] == '1') {
                visited[p.r-1][p.c] = true;
                q.add(new Pair(p.r - 1, p.c));
            }
            if (p.r < grid.length - 1 && !visited[p.r + 1][p.c] && grid[p.r + 1][p.c] == '1') {
                visited[p.r+1][p.c] = true;
                q.add(new Pair(p.r + 1, p.c));
            }
            if (p.c > 0 && !visited[p.r][p.c - 1] && grid[p.r][p.c - 1] == '1') {
                visited[p.r][p.c-1] = true;
                q.add(new Pair(p.r, p.c - 1));
            }
            if (p.c < grid[0].length - 1 && !visited[p.r][p.c + 1] && grid[p.r][p.c + 1] == '1') {
                visited[p.r][p.c+1] = true;
                q.add(new Pair(p.r, p.c + 1));
            }
        }
    }
}