package com.experiment;

class Rectangle{
    public double area(int length, int width){
          return  length*width;
    }
}
class Square extends Rectangle{
    public double area(double length, double width){
          return  (int) Math.pow(length, 3);
    }
    
    public double area(int length, float width){
        return  (int) Math.pow(length, 2);
  }
    
} 
public class Test1{
    public static void main(String args[]){
          Square r = new Square();
          System.out.println(r.area(5 , 4));
    }
}