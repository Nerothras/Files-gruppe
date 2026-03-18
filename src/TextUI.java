import java.util.Scanner;

public class TextUI {


    private static Scanner scanner = new Scanner(System.in);

    public void sendMessage(String msg){ // se det her som den besked der kommer i objektet i parentsen
        printHashTags();
        System.out.println(msg);
        printHashTags();
    }

    public static String promptString(String msg){
        printHashTags();
        System.out.println(msg);
        String input = scanner.nextLine();
        printHashTags();
        return input;
    }

    public int promptInt(String msg){
        printHashTags();
        System.out.println(msg);
        int input = scanner.nextInt();
        scanner.nextLine();
        printHashTags();
        return input;
    }

    private static void printHashTags(){
        System.out.println("###############");
    }


}
