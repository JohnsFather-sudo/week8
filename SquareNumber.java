import java.util.Scanner;

class SquareNumber {

    
    int square(int number) {
       
        return number * number;
    }

    
    public static void main(String[] args) 
    {

       
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter an integer number: ");
        int num = sc.nextInt();

        
        SquareNumber obj = new SquareNumber();

        
        int result = obj.square(num);

       
        System.out.println("Square of the number is: " + result);

        
        
    }
}
