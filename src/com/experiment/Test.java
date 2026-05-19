package com.experiment;

class Test{
    public void display(int x, float y){
            System.out.println(x+y);
    } 
    public int display(int p, double q){
            return (int)(p+q);
    }
    public static void main(String args[]){
            Test test = new Test();
            test.display(4, 5.0);
            System.out.println(test.display(4, 5.0));
    }
} 