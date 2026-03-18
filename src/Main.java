import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Player> team = new ArrayList<>();
    static String textUI = TextUI.promptString("Hvad er spillerens navn?");


    static String header;

    public static void main(String[] args) {


        File file = new File("data/Playerdata.csv");

        try {
            Scanner reader = new Scanner(file);
            header = reader.nextLine();// skipper header

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] data = line.split(",");

                Player p1 = new Player(data[0], data[1], Integer.parseInt(data[2].trim()), Integer.parseInt(data[3].trim())
                );

                team.add(p1);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        // testkode
        displayTeam(team);

        team.get(0).setPosition("Keeper");
        team.get(1).setPosition("HB");
        team.get(2).setPosition("VM");
        //team.add(new Player("Lars", "VB", 0, 0));

        displayTeam(team);
        boolean continueRegistration = true;
        while (continueRegistration) {
            String input = TextUI.promptString("vil du oprette en ny spiller?/N");
            if (input.equals("Y")) {
                createPlayer();
            } else {
                continueRegistration = false;
            }


        }

        saveData(team);
    }


    public static void saveData(ArrayList<Player> team) {

        try {
            FileWriter writer = new FileWriter("data/Playerdata.csv");
            writer.write("Name,Position,Heartrate,CollisionCount\n");


            for (Player p : team) {
                writer.write(
                        p.getName() + "," + p.getPosition() + "," + p.getHeartrate() + "," + p.getCollisionCount() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }


    public static void displayTeam(ArrayList<Player> team) {

        for (Player p : team) {
            System.out.println(p);
        }

    }


    public static void createPlayer() {

        team.add(new Player("", "", 0, 0));

    }
}




