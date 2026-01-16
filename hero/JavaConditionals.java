public class JavaConditionals {
    public static void main(String[] args) {
        System.out.println(true);
        System.out.println(false);
        if (5>6) {
            System.out.println("5 is greater than 6");
            
        }else{
            System.out.println(6 is greater than5);
        }
        int myGrade = 89;
        if (myGrade> 90 && myGrade<100) {
            System.out.println("Your grade is A");
        }
        else if (myGrade >80 && myGrade<90) {
            System.out.println("Your grade is B");
            
        }
        else if (myGrade > 70 && myGrade<80) {
            System.out.println("Your grade is C");

        }
        else if (myGrade>60 && myGrade<70) {
            System.out.println("Your grade is F , You have to leave because nobody ever get 'F' before");
            
        }
        else System.out.println("Invalvid Grade");
    }
}
