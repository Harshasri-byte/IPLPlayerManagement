package view;

import model.Player;

import java.util.List;

public class PlayerView {
public void displayPlayer(Player player) {
System.out.println(player);
}

public void displayAllPlayers(List<Player> players) {
    for (Player p : players) {
        System.out.println(p);
    }
}

public void displayTopScorer(Player player) {
    System.out.println("Top Scorer: " + player);
}

public void displayTopWicketTaker(Player player) {
    System.out.println("Top Wicket-Taker: " + player);
}
}