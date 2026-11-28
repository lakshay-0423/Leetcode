class Pair{
    int r;
    int c;
    Pair(int r,int c){
        this.r=r;
        this.c=c;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        Queue<Pair> q=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2) q.add(new Pair(i,j));
                else if(grid[i][j]==1) fresh++;
            }
        }
        int time=0;
        while(!q.isEmpty() && fresh!=0){
            int size=q.size();
            for(int i=0;i<size;i++){
                Pair p=q.remove();
                int r=p.r;
                int c=p.c;
                if(r>0 && grid[r-1][c]==1){
                    grid[r-1][c]=2;
                    fresh--;
                    q.add(new Pair(r-1,c));
                }
                if(c>0 && grid[r][c-1]==1){
                    grid[r][c-1]=2;
                    fresh--;
                    q.add(new Pair(r,c-1));
                }
                if(r<n-1 && grid[r+1][c]==1){
                    grid[r+1][c]=2;
                    fresh--;
                    q.add(new Pair(r+1,c));
                }
                if(c<m-1 && grid[r][c+1]==1){
                    grid[r][c+1]=2;
                    fresh--;
                    q.add(new Pair(r,c+1));
                }
            }
            time++;
        }
        if(fresh!=0) return -1;
        return time;
    }
}