class NumberCheck {

    
    void checkNumber(int num) {
        if (num > 0) {
            System.out.println(num + " is Positive");
        } else if (num < 0) {
            System.out.println(num + " is Negative");
        } else {
            System.out.println("Number is Zero");
        }
    }

  
    void checkNumber(int num, boolean flag) {
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }

    public static void main(String[] args) {

        NumberCheck obj = new NumberCheck();

        
        obj.checkNumber(7);

        
        obj.checkNumber(7, true);
    }
}
