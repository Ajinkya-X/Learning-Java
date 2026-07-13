public class nestedif {
    public static void main(String[] args){


        int age = 21;
        boolean hasLicense = true;

        if(age > 18)
        {
            if(hasLicense)
            {
                System.out.println("You are eligible to drive");
            }
            else
            {
                System.out.println("You need license to drive");
            }
            
        }
        else 
        {
            System.out.println("You are underage");
        }
    }
    
}
