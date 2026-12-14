package model;

public class Reward {
    private int id, xp;
    private String name;

    public Reward(int id, String name, int xp) {
        this.id = id;
        this.name = name;
        this.xp = xp;
    }

    public int getId() { return id; }
    public int getXp() { return xp; }
    public String getName() { return name; }

    public void display() {
        System.out.println(id + ". " + name + " - " + xp + " XP");
    }
}
