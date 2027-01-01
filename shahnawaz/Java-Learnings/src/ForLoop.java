import java.util.Scanner;

public class ForLoop {
    public static void main(String[] args){
        // Count down to quit
//        for(int i = 10; i > 0; i--) {
//            System.out.println("Game ending in " + i);
//        }
//        System.out.println("You have quit the game!");

        //for loop execute some code for a certain amount of time
        // Initilization, condition, update
//        for (int i = 0; i < 10; i++ ) {
//            System.out.println(i);
//        }

        //Taking input from user that how many times you wanted to loop and printing it
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter how many time you wanted to loop: ");
        int max = scanner.nextInt();

        for (int i = 0; i < max; i++) {
            System.out.print(i);
        }

        scanner.close();
    }
}
