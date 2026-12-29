class Solution {
    public int countBattleships(char[][] board) {
        int m=board.length ;
        int n=board[0].length ;
        boolean[][] visited=new boolean[m][n] ;
        int count=0 ; 
        int[][] directions={
            {0,1},
            {0,-1},
            {1,0},
            {-1,0}
        } ;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){ 
                if(board[i][j]=='X' && !visited[i][j]){
                    count++ ;
                    Queue<int[]>queue=new LinkedList<>() ;
                    queue.add(new int[]{i,j});
                    visited[i][j]=true;
                    while(!queue.isEmpty()){
                        int[] curr=queue.poll() ;
                        int row=curr[0] ;
                        int col=curr[1] ;
                        for(int[] dir:directions){
                            int nr=row+dir[0] ;
                            int nc=col+dir[1] ;
                            if(nr>=0 && nr<m && nc>=0 && nc<n && board[nr][nc]=='X' && !visited[nr][nc]){
                                visited[nr][nc]=true;
                                queue.add(new int[]{nr,nc}) ;
                            }
                        }
                    }
                }

            }
        }
        return count ;
    }
}
