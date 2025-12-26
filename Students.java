public class Students
{
    public void sleep(int id, String name)//common behaviour is method. i.e Common behaviors --> Methods
    {
        System.out.println("the student with id: " + id + "&name:" + name + " sleeps in class");
    }
    public static void main(String[] args)
    {
        Students obj = new Students();
        obj.sleep(12, "someoen");
    }
}