package model;

public class Player {
private String name;
private int runs;
private int wickets;

public Player(String name, int runs, int wickets) {
    this.name = name;
    this.runs = runs;
    this.wickets = wickets;
}

public String getName() {
    return name;
}

public int getRuns() {
    return runs;
}

public int getWickets() {
    return wickets;
}

public void setRuns(int runs) {
    this.runs = runs;
}

public void setWickets(int wickets) {
    this.wickets = wickets;
}

@Override
public String toString() {
    return "Player{" +
            "name='" + name + '\'' +
            ", runs=" + runs +
            ", wickets=" + wickets +
            '}';
}
}