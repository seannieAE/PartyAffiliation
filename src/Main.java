import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String affiliationD= "Donkey and D";
        String affiliationR= "Elephant and R";
        String affiliationI= "Person and I";
        System.out.println("Enter party affiliation: ");

        if (affiliationI == "Person and I"){
            System.out.println("The symbol for the independent party is " + affiliationI);
        }
        else if (affiliationD == "Donkey and D") {
            System.out.println("The symbol for the democratic party is "+ affiliationD);
        }
        else {
            System.out.println("The symbol for the republican party is "+ affiliationR);
        }


    }
}