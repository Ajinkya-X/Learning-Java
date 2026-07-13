public class Conditional{
    public static void main(String[] args){

        // int age = 21;

        // if(age > 18)
        // {
        //     System.out.println("You are Adult");
        // }
        // else 
        // {
        //     System.out.println("You are Child");
        // }
        
        int age =12;
        
        if(age > 18)
        {
            System.out.println("You are eligble for license");
        }
        else if(age >=16 && age <=18)
        {
            System.out.println("You are Minor");
        }
        else
        {
            System.out.println("You are Child");
        }
    }
}
