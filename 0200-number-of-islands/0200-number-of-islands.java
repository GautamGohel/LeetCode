class Solution {

    class Pair{
        int first;
        int second;
        Pair(int first,int second){
            this.first=first;
            this.second=second;
        }
    }

    public void bfs(int row,int col,char[][] grid,int m,int n){
        Queue<Pair>q=new LinkedList<Pair>();
        q.add(new Pair(row,col));
        grid[row][col]='0';
        while(!q.isEmpty()){
            int currrow=q.peek().first;
            int currcol=q.peek().second;
            q.remove();
            int[] delrow={-1,1,0,0};
            int[] delcol={0,0,-1,1};
            for(int i=0;i<4;i++){
                int newrow=currrow+delrow[i];
                int newcol=currcol+delcol[i];
                if(newrow>=0 && newrow<m && newcol>=0 && newcol<n && grid[newrow][newcol]=='1'){
                    q.add(new Pair(newrow,newcol));
                    grid[newrow][newcol]='0';
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int cnt=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1'){
                    cnt++;
                    bfs(i,j,grid,m,n);
                }
            }
        }
        return cnt;
    }
}