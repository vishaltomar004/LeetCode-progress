func numIslands(grid [][]byte) int {
    
    row:= len(grid)
    if row == 0 {
		return 0
	}
    col:= len(grid[0])

    island :=0
    visited := make([][]int , row)
    for i := range visited {
		visited[i] = make([]int, col)
	}
    xdr :=[4]int{-1,0,1,0}
    ydr :=[4]int{0,1,0,-1}
for i :=0; i<row ; i++ {
            for j :=0 ; j<col; j++ {
                if visited[i][j] !=1 && grid[i][j] == '1' {
                    bfs(grid , visited , i , j, xdr , ydr)
                    island++
                }
            }
        }
return island  
}
func bfs(grid [][]byte , visited [][]int , x int,  y int, xdr [4]int ,  ydr [4]int){

    visited[x][y] = 1

    for i :=0 ; i<4 ; i++ {
         newR := x + xdr[i]
         newY := y +ydr[i]

        if newR >=0 && newR < len(grid) && newY >=0 && newY < len(grid[0]) && grid[newR][newY] == '1' && visited[newR][newY] != 1 {
            bfs(grid , visited ,  newR, newY , xdr , ydr)
        }
    }
}


