public class Calculator
{
    
  public static void add(int a,int b)
  {
      int sum = a+b;
      System.out.println("sum: " +sum);
  }
  public static void subtract(int a,int b)
  {
      int sub = a-b;
      System.out.println("sub: " +sub);
  }
  public static void divide(int a,int b)
  {
      int div = a/b;
      System.out.println("div: " +div);
  }
  public static void multiply(int a,int b)
  {
      int mul = a*b;
      System.out.println("mul: " +mul);
  }
  public static void main(String[] args)
  {
      add(1,2);
  }
}