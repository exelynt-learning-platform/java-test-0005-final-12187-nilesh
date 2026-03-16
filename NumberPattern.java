import java.lang.*;

class NumberPattern{

    public static void main(String argv[])
    {
        int i = 0;
        int j = 0;
        int num = 0;
        int row = 5;
        
        for(i = 1; i <= row; i++){

            
            for( j = 1; j <= row ; j++)
            {
                
                if(j <= i)
                {
                    num++;
                    System.out.print(num + " ");
                }
            }

            System.out.println();
        }
    }
}