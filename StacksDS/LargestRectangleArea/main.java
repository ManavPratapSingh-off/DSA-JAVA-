package DSA2.StacksDS.LargestRectangleArea;


import java.util.*;


public class main {
    public static void main(String[] args) {
        int[] A = {2, 1, 5, 6, 2, 3};
        int[] rightKeeper = giveRightKeeper(A);
        int[] leftKeeper = giveLeftKeeper(A);
        
        System.out.println(Arrays.toString(leftKeeper));
        System.out.println(Arrays.toString(rightKeeper));
        
        int[] areas = new int[A.length];
         for (int k=0; k<A.length; k++) {
            int area = 0;
            if (leftKeeper[k]!=-1 && rightKeeper[k]!=-1) {
                area = A[k]*(rightKeeper[k]-leftKeeper[k]-1);
            } else if (leftKeeper[k]!=-1) {
                area = A[k]*(A.length-leftKeeper[k]-1);
            } else if (rightKeeper[k]!=-1) {
                area = A[k]*(rightKeeper[k]);
            } else {
                area = A[k]*A.length;
            }

            areas[k] = area;
        }
        
        System.out.println(Arrays.toString(areas));
        
    }
    
    public static int[] giveRightKeeper (int[] A) {
        int[] rightKeeper = new int[A.length];
        Stack<Integer> keeper = new Stack<>();
         for (int j=A.length-1; j>=0; j--) {
            int num = A[j];
            if (keeper.isEmpty()) {
                rightKeeper[j] = -1;
                keeper.push(j);
            } else if (A[keeper.peek()]<num) {
                rightKeeper[j] = keeper.peek();
                keeper.push(j);
            } else if (A[keeper.peek()]>=num) {
                while (!keeper.isEmpty() && !(A[keeper.peek()]<num)) {
                    keeper.pop();
                }
                if (keeper.isEmpty()) {
                    rightKeeper[j] = -1;
                    keeper.push(j);
                } else {
                    rightKeeper[j] = keeper.peek();
                    keeper.push(j);
                }
            }

        }
        
        return rightKeeper;
    }
    
    public static int[] giveLeftKeeper (int[] A) {
        int[] leftKeeper = new int[A.length];
        Stack<Integer> keeper = new Stack<>();
        int i=0;
        for (int num : A) {
            if (keeper.isEmpty()) {
                keeper.push(i);
                leftKeeper[i] = -1;
            } else if (A[keeper.peek()]<num) {
                leftKeeper[i] = keeper.peek();
                keeper.push(i);
            } else if (A[keeper.peek()]>=num) {
                while (!keeper.isEmpty() && !(A[keeper.peek()]<num)) {
                    keeper.pop();
                }
                if (keeper.isEmpty()) {
                    leftKeeper[i] = -1;
                    keeper.push(i);
                } else {
                    leftKeeper[i] = keeper.peek();
                    keeper.push(i);
                }
            }
            i++;
            
        }
        
        return leftKeeper;
    }
}
