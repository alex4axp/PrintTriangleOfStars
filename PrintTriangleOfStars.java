
package printtriangleofstars;

import java.util.Scanner;


public class PrintTriangleOfStars {

   
    public static void main(String[] args) {
    Scanner inp=new Scanner(System.in);
    System.out.print("Enter number of rows : ");
    int r=inp.nextInt();
    for(int i=1;i<=r;i++){//
    for(int s=r;s>i;s--){
    System.out.print(" ");
    }   
    for(int x=1;x<=i;x++){
    System.out.print("*");
   }
     
   System.out.print("\n");
           
   }
   inp.close();
    }
    
}
