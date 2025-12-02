public class Monster extends Entity {
    private static final String[] MONSTER_ART = {
            "  \\  /                ",
            "  _\\|/_               ",
            " / o o \\              ",
            "|   ^   |             ",
            "|  \\_/  |             ",
            "\\/`-'\\/              ",
            " / / \\ \\             ",
            "/ /   \\ \\            ",
            "`-'   `-'             "
    };

    Monster(String name, int health, int attackPower) {
        super(name, health, attackPower);
    }



    @Override
    public String toString() {
        return "Здоровье монстра: " + getHealth() + "hp\n" + String.join("\n", MONSTER_ART);
    }

}
