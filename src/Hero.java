import java.util.Random;

public class Hero extends Entity{
    private static final String[] HERO_ART = {
            "    .---.               ",
            "   /_____|              ",
            "  | (\") |              ",
            "   |  _  |              ",
            "/| / \\ |\\             ",
            "(_|/   \\|_)            ",
            "   |  ,  |              ",
            "  | / \\ |              ",
            " \\/   \\/              "
    };
    private int level;
    Hero(String name, int health, int attackPower, int level) {
        super(name, health, attackPower);
        this.level = level;
    }
    Random random = new Random();
    public int getLevel() {
        return level;
    }

    @Override
    public void setAttackPower(int attackPower) {

        super.setAttackPower(attackPower);
        attackPower = attackPower + (level - 1);

    }

    public int criticalAttackPower()
    {
        int good;
        if (random.nextInt(4) == 0)
        {
            good = getAttackPower() + 1;
            System.out.println("КРИТИЧЕСКИЙ УДАР +1 К УРОНУ");
        }
        else {good = getAttackPower() + 1;}
        return good;
    }

    @Override
    public String toString() {
        return "Здоровье героя: " + getHealth() + "hp\n" + String.join("\n", HERO_ART);
    }

}
