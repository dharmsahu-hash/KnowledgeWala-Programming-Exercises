import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //This is JAVA

        /*
            This is Multiline Comment
            This is Second Line Comment
         */
        System.out.print("I like pizza\n");
        System.out.println("It tastes very good!");

        //Variables:
        //Steps to create a variable is 1. Decleration, Assignment.

        //Primitive - int, boolean, double, char
        //Integer:
        int age = 25;
        int year = 2025;
        int quantity = 2;
        System.out.println("This is my Age:" + age);

        //Double:
        double price = 19999.99;
        double gpa = 3.5;
        double temperature = -12.5;
        System.out.println("$" + price);

        //Char:
        char grade = 'A';
        char symbol = '!';
        char currency = '$';
        System.out.println(grade);

        //Boolean
        boolean isStudent = false;
        boolean isOnline = true;
        if(isStudent){
            System.out.println("Your a Student");
        }
        else {
            System.out.println("You are not a Student");
        }

        //String:
        String name = "Bro Code";
        String food = "pizza";
        String email = "fake123@gmail.com";
        String car = "MUstang";
        String color = "red";

        System.out.println("Hello " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your GPA is " + gpa);
        System.out.println("Your average letter grade is: " + grade);

        System.out.println("Your choice is: " + color +  " " + year + " " + car);
        System.out.println("The price is: " + currency + price);
        boolean isForSale = false;

        if (isForSale) {
            System.out.println("This is a " + car + " for sale");
        }
        else {
            System.out.println("This is a " + car + " not for sale");
        }

        //Scanner User Input
        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter your name: ");
//        String name1 = scanner.nextLine();
//
//        System.out.print("Enter your age: ");
//        String age1 = scanner.nextLine();
//
//        System.out.println("Hello " + name1);
//        System.out.println("Your are " + age1 + " years old");

        //MAD Libs Game:
        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;

        System.out.print("Enter an adjective (description): ");
        adjective1 = scanner.nextLine();
        System.out.print("Enter a noun (animal or person): ");
        noun1 = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adjective2 = scanner.nextLine();
        System.out.print("Enter a verb end with -ing (action): ");
        verb1 = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adjective3 = scanner.nextLine();

        System.out.println("\nToday I went to a " + adjective1 + " zoo");
        System.out.println("In an exhibit, I saw a " + noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
        System.out.println("I was " + adjective3 + "!");

        scanner.close();

    }
}
