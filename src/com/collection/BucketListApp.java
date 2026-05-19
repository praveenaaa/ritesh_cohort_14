package com.collection;

import java.util.ArrayList;

class BucketListApp {

   public static void main(String[] args) {
      
       ArrayList<String> bucketList = new ArrayList<>();

      
       bucketList.add("Travel to Japan");//0
       bucketList.add("Skydive");//1
       bucketList.add("Learn to play guitar");//2
       bucketList.add("Write a book");//3

      
       System.out.println("Initial Bucket List: " + bucketList);

       
       bucketList.add(2, "Run a marathon");//2
       System.out.println("After adding 'Run a marathon': " + bucketList);

      
       if (bucketList.contains("Skydive")) {
           System.out.println("Skydive is on the bucket list.");
       }

      
       int index = bucketList.indexOf("Write a book");//4
       System.out.println("Write a book is at index: " + index);

      
       String item = bucketList.get(1);  
       System.out.println("Item at index 1: " + item);

      
       bucketList.set(0, "Travel to Italy");
       System.out.println("After modifying: " + bucketList);

      
       bucketList.remove("Run a marathon");
       System.out.println("After removing 'Run a marathon': " + bucketList);

      
       bucketList.remove(2);  
       System.out.println("After removing item at index 2: " + bucketList);

      
       int size = bucketList.size();
       System.out.println("Number of items in the bucket list: " + size);

      
       bucketList.clear();
       System.out.println("After clearing, bucket list: " + bucketList);

      
       if (bucketList.isEmpty()) {
           System.out.println("The bucket list is now empty.");
       }
   }
}

