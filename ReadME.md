//java code for stack class

import java.util.*;

public class Stack {
    public int size;
    private Integer[] array;
    private int currentIdx = 0;
    private minValMaintainer;
    
    public Stack (int val) throws Exception {
        if (val<=0) {
            throw new Exception("given stack size is not applicable.");
        } else {
            this.size = val;
            this.array = new Integer[this.size];
            this.minValMaintainer = new Stack(this.size);
        }
    }
    
    public void push (int val) throws Exception { //handle the minValue simultaneously while pushing values.
        Integer subjectVal = Integer.valueOf(val);
        if (this.currentIdx==this.size) {
            throw new Exception("Stack is already full, cannot push more values.");
        } else {
            this.array[this.currentIdx] = subjectVal;
            currentIdx++;
        }
    }
    
    public int pop () throws Exception { //return the last assigned value
        Integer tmpVal = this.array[0];
        if (tmpVal==null) {
            throw new Exception ("Stack is already empty.");
        }
        tmpVal = this.array[currentIdx-1];
        this.array[this.currentIdx-1] = null;
        currentIdx--;
        return tmpVal.intValue();
    }
    
    public int minimumValue () {
        
    }
    
    public static void main (String[] args) {
        try {
            Stack stack = new Stack(4);
            for (int i=0; i<stack.size; i++) {
                stack.push(i*37);
            }
            for (int i=0; i<stack.size; i++) {
                System.out.print(stack.pop()+" ");
            }
            System.out.println();
            // stack.push(123);
            System.out.println(stack.pop());
        } catch (Exception e) {
            System.out.println("Error : "+e.getMessage());
        }
    }
}

