import java.util.*;
public class transpose {
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in) ;
           
             int arr[][]=new int[4][4];
            System.out.print("ENTER THE VALUES OF THE 4*4 MATRIX: ");
            for(int i=0;i<4;i++) 
                {
                for(int j=0;j<4;j++)
                {
                    arr[i][j]=sc.nextInt();
                }
            }
            System.out.println("THE MATRIX IS :");
             for(int i=0;i<4;i++) 
                {
                for(int j=0;j<4;j++)
                {
                 System.out.print(arr[i][j] +" ");
                    
                }System.out.println();
            
            }
        System.out.println("THE TRANSPOSED MATRIX IS :");
             for(int i=0;i<4;i++) 
                {
                for(int j=0;j<4;j++)
                {
                 System.out.print(arr[j][i] +" ");
                    
                }System.out.println();
            
        
            }   sc.close();
         }
    }


