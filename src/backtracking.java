
//Rat in maze --very imp--2 direction
/*
public class backtracking {
    public static void main(String[] args) {
        int  rows=2;int col=2;
        int count=maze(1,1,rows,col);
        System.out.println(count);
    }
    public static int maze(int sr,int sc,int er,int ec){
        if(sr>er||sc>ec) return 0;
        if(sr==er&&sc==ec) return 1;
        int downWays=maze(sr+1,sc,er,ec);
        int rightWays=maze(sr,sc+1,er,ec);
        int TotalWays=downWays+rightWays;
        return TotalWays;
    }
}
 */
//q2 rat in maze path--2 direction
/*
public class backtracking {
    public static void main(String[] args) {
        int row=3;
        int col=3;
        maze(1,1,row,col,"");
       // System.out.println(count);

    }

    private static void maze(int sr, int sc, int er, int ec,String s) {
        if(sr>er||sc>ec) return ;
        if(sr==er&&sc==ec) {
            System.out.println(s);
            return;
        }

        //go right
        maze(sr+1,sc,er,ec,s+"D");
        //go down
        maze(sr,sc+1,er,ec,s+"R");
    }
}
*/

//Rat in maze --very imp--4 direction

//chatgbt
/*

public class backtracking {
    public static void main(String[] args) {
        int  rows=4;int col=4;
        int count=maze(0,0,rows-1,col-1);
        System.out.println(count);
    }
    public static int maze(int sr,int sc,int er,int ec){
       if(sr<1||sc<1) return 0;
        if(sr>er||sc>ec) return 0;
        if(sr==er&&sc==ec) return 1;
        int downWays=maze(sr+1,sc,er,ec);
        int rightWays=maze(sr,sc+1,er,ec);
        int upWays=maze(sr-1,sc,er,ec);
        int leftWays=maze(sr,sc-1,er,ec);
        int TotalWays=downWays+rightWays+upWays+leftWays;
        return TotalWays;
    }
}

 */

//Rat in race path --4 direction

//chatgbt
/*
public class backtracking {
    public static void main(String[] args) {
        int  rows=4;int col=4;
        maze(1,1,rows-1,col-1," ");

    }
    public static void maze(int sr,int sc,int er,int ec,String s){
        if(sr<1||sc<1) return ;
        if(sr>er||sc>ec) return ;
        if(sr==er&&sc==ec){
            System.out.println(s);
            return ;
        }
        //int downWays
        maze(sr+1,sc,er,ec,s+"D");
        //int rightWays=
                maze(sr,sc+1,er,ec,s+"r");
        //int upWays
        maze(sr-1,sc,er,ec,s+"U");
        //int leftWays=
                maze(sr,sc-1,er,ec,s+"L");

    }
}

 */


//rat in maze is visited
/*
public class backtracking {
    public static void main(String[] args) {
        int  rows=4;int col=4;
        boolean[][] isVisited=new boolean[rows][col];
        maze(0,0,rows-1,col-1,"",isVisited);

    }
    public static void maze(int sr,int sc,int er,int ec,String s,boolean[][] isVisited){
        if(sr<0||sc<0) return ;
        if(sr>er||sc>ec) return ;
        if(isVisited[sr][sc]==true) return;
        if(sr==er&&sc==ec){
            System.out.println(s);
            return ;
        }
        isVisited[sr][sc]=true;
        //int downWays
        maze(sr+1,sc,er,ec,s+"D",isVisited);
        //int rightWays=
        maze(sr,sc+1,er,ec,s+"R",isVisited);
        //int upWays
        maze(sr-1,sc,er,ec,s+"U",isVisited);
        //int leftWays=
        maze(sr,sc-1,er,ec,s+"L",isVisited);
//backtracking
        isVisited[sr][sc]=false;
    }
}
 */

//a maze is an N*N binarry matrix of blocks where the upper left block is known as the source block,and the lower rightmost block is known as the destination block.if we consider the maze then maze[0][0] is the source and maze [N-1][N-1]
//is the destination. our maun task is to reach dest from sourcs we have considered a rat as the char that can move foreward or down  int maze matrx a few dead blocks will be denoted by 0 nd active blocks be denoted  y 1 a rat can move in the active blocks
/*
public class backtracking {
    public static void main(String[] args) {
        int rows=4;
        int cols=6;
        int[][] maze={{1,0,1,0,1,0},
                {1,0,1,1,1,0},
                {1,1,1,0,1,0},
                {1,0,1,0,1,1}};
        print(0,0,rows-1,cols-1," ",maze) ;
          public static void print(int sr,int sc,int er,int ec,String s,int[][] isVisited){

        }
    }
}
 */
//permutation
/*
public class backtracking {
    public static void printf(String str,String t){
        if(str.equals("")){
            System.out.println(t);
            return;
        }
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);//b
            String left=str.substring(0,i);//a
            String right=str.substring(i+1);//c
            String rem=left+right;
            printf(rem,t+ch);
        }
    }
    public static void main(String[] args) {
String str="abc";
printf(str," ");
    }
}
 */



 