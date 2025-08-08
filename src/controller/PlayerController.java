package controller;

import model.Player;
import view.PlayerView;

import java.util.ArrayList;
import java.util.List;

public class PlayerController {
private List<Player> players = new ArrayList<>();
private PlayerView view = new PlayerView();

public void addPlayer(String name, int runs, int wickets) {
    players.add(new Player(name, runs, wickets));
}

public void showAllPlayers() {
    view.displayAllPlayers(players);
}

public void showTopScorer() {
    Player top = null;
    for (Player p : players) {
        if (top == null || p.getRuns() > top.getRuns()) {
            top = p;
        }
    }
    if (top != null) view.displayTopScorer(top);
}

public void showTopWicketTaker() {
    Player top = null;
    for (Player p : players) {
        if (top == null || p.getWickets() > top.getWickets()) {
            top = p;
        }
    }
    if (top != null) view.displayTopWicketTaker(top);
}
}