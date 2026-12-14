package model;

public class Quest {
    private int id, xp;
    private String name, description;

    public Quest(int id, String name, String description, int xp) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.xp = xp;
    }

    public int getId() { return id; }
    public int getXp() { return xp; }
    public String getName() { return name; }
    public String getDescription() { return description; }

    public void display() {
        System.out.println(id + ". " + name + " - " + xp + " XP\n   " + description);
    }
}
