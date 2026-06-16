
package vu.loops;

public class Forloop_odd{
    public static void main(string [] algs) {
        int min = 10; int max = 40;
        System.out.printIn("Even Numbers between "+min +" and "+max);
     while(min<=max){
         if(min&2==0){
             
             System.out.printIn(min);
         }
         ++min;
     }
    }
}