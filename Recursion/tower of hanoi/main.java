import java.util.*;

public class main {
    public static void main (String[] args) {
        // int[][] M = {
        //     {1,0,0},
        //     {2,0,0},
        //     {3,0,0},
        //     {4,0,0}
        // };
        char A = 'A';
        char B = 'B', C = 'C';
        int N = 4;
        reStack(N, A, B, C);
    }

    static int steps_for (int N) {
        return (N==1)? 1 : (2*steps_for(N-1)+1);      //number of steps
    }

    static void reStack (int N, char A, char B, char C) {
        
        if (N==0) return;
        else{
            reStack(N-1, A, C, B);
            System.out.println(N+" from "+A+" to "+C);
            reStack(N-1, B, A, C);
        }

    }
    
}
