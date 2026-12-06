class Solution {
    
    class Pair{
        int first;
        int second;
        public Pair(int first,int second){
            this.first=first;
            this.second=second;
        }
    }

    public void bfs(int i,int j, char[][] grid,int[][] visited,int m,int n){
        Queue<Pair>q=new LinkedList<Pair>();
        q.add(new Pair(i,j));
        visited[i][j]=1;
        int[] delrow={-1,1,0,0};
        int[] delcol={0,0,-1,1};
        while(!q.isEmpty()){
            int a=q.peek().first;
            int b=q.peek().second;
            q.remove();
            for(int k=0;k<4;k++){
                int newrow=a+delrow[k];
                int newcol=b+delcol[k];
                 if(newrow>=0 && newcol>=0 && newrow<m && newcol<n){
                        if(visited[newrow][newcol]==0 && grid[newrow][newcol]=='1'){
                            visited[newrow][newcol]=1;
                            q.add(new Pair(newrow,newcol));
                    }
                }
            }
        }
    }

    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][] visited=new int[m][n];
        int cnt=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(visited[i][j]==0 && grid[i][j]=='1'){
                    cnt++;
                    bfs(i,j,grid,visited,m,n);
                }
            }
        }
        return cnt;
    }
}