public class ternaryo {
    public static void main(String[] args){

        int age = 21;

        String result = (age >= 18)?"Adult" : "Minor" ;

        System.out.println(result);



        //Nested Ternary Operation

        int grade = 88;

        String result2 =(grade >= 90)?"A" :(grade >= 80)?"B" :(grade >= 70)?"C" :(grade >= 60)?"D" :"F";

        System.out.println(result2) ;




    }
}
