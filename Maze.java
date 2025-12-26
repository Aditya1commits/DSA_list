public class Maze{
    public static void printSolution(int sol[][]){
        for(int i=0;i<sol.length;i++){
            for(int j=0;j<sol.length;j++);
        }
    }
    public static void solveMaze(int maze[][]){
        int N = maze.length;
        int sol[][] = new int[N][N];
        if(solveMazeUtil(maze,0,0,sol)== false){
            System.out.print("Solution doesn't exist");
            return false;
        }   
        printSolution(sol);
        return true;
    }

    public static boolean solveMazeUtil(int maze[][],int x,int y,int sol[][]){
        return true;
    }
    public static void main(String[] args) {
        int maze[][] = {{1,0,0,0},
                        {1,1,0,1},
                        {0,1,0,0},
                        {1,1,1,1}};

        solveMaze(maze);
    }
}