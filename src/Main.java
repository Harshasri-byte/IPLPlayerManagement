import controller.PlayerController;
import java.util.Scanner;

public class Main {
public static void main(String[] args) {
PlayerController controller = new PlayerController();
Scanner sc = new Scanner(System.in);
int choice;

    do {
        System.out.println("\n1. Add Player\n2. Show All Players\n3. Show Top Scorer\n4. Show Top Wicket Taker\n5. Exit");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter runs: ");
                int runs = sc.nextInt();
                System.out.print("Enter wickets: ");
                int wickets = sc.nextInt();
                controller.addPlayer(name, runs, wickets);
                break;
            case 2:
                controller.showAllPlayers();
                break;
            case 3:
                controller.showTopScorer();
                break;
            case 4:
                controller.showTopWicketTaker();
                break;
            case 5:
                System.out.println("Exiting...");
                break;
        }
    } while (choice != 5);

    sc.close();
}
}