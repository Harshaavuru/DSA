class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length ;
        int n=grid[0].length ; 
        Queue<int[]>queue=new LinkedList<>() ;
        int fresh=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    queue.add(new int[]{i,j});
                }
                else if(grid[i][j]==1){
                    fresh++ ;
                }
            }
        } 
        int[][] directions={
            {0,1},
            {0,-1},
            {1,0},
            {-1,0}
        } ;
        int minutes=0;
        while(!queue.isEmpty() && fresh>0){
            int size=queue.size() ;
            for(int i=0;i<size;i++){
                int[] curr=queue.poll() ;
                int r=curr[0] ;
                int c=curr[1] ;
                for(int[] dir:directions){
                    int nr=r+dir[0] ;
                    int nc=c+dir[1] ;
                    if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]==1){
                        grid[nr][nc]=2 ;
                        fresh-- ;
                        queue.add(new int[]{nr,nc}) ;
                    }
                }
            } 
            minutes++ ;
        } 
        if(fresh>0){
            return -1 ;
        }
        return minutes ;
    }
}