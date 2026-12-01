class Info{
    int y, x;
    public Info(int y, int x) {
        this.y=y;
        this.x=x;
    }
}

class Solution {
    int[] dy = new int[]{-1,0,1,0};
    int[] dx = new int[]{0,1,0,-1};

    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int answer = 0;
        boolean[][] visited = new boolean[row][col];

        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(visited[i][j] || grid[i][j]=='0') continue;
                answer++;
                Queue<Info> q = new LinkedList<>();
                q.offer(new Info(i,j));
                visited[i][j] = true;

                while(!q.isEmpty()){
                    Info ii = q.poll();
                    int cx = ii.x;
                    int cy = ii.y;
                    for(int k=0;k<4;k++){
                        int nx = cx+dx[k];
                        int ny = cy+dy[k];
                        if(nx>=0 && ny>=0&&nx<col && ny<row &&!visited[ny][nx] && grid[ny][nx]=='1'){
                            visited[ny][nx]=true;
                            q.offer(new Info(ny, nx));
                        }
                    }
                }
            }
        }

        return answer;
    }
}