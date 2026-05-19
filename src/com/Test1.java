package com;

class Rectangle{
     int area(int length, int width){
          return  length*width;
    }
}
class Square extends Rectangle{
    public double area(double length, double width){
          return  (int) Math.pow(length, 2);
    }
} 
public class Test1{
    public static void main(String args[]){
          Rectangle r = new Square();
          System.out.println(r.area('A' , 'a'));
    }
}