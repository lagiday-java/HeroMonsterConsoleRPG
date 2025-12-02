import java.util.Random;

public class Entity {
    Random random = new Random();
    private String name;
    private int health;
    private int attackPower;

    Entity(String name, int health, int attackPower)
    {
        if (name != null){
        this.name = name;}
        if (health != 0)
        {
        this.health = health;
        } else {this.health = 0;}
        if (attackPower != 0){
        this.attackPower = attackPower;} else {this.attackPower = 0;}
    }

    public String getName()
    {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getAttackPower() {
        return attackPower + random.nextInt(3) + 1;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public void entityDie()
    {
        if (health <= 0)
        {
            System.out.println(name + " был убит!");
        }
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


    public void takeDamage(int damage) {
        int newHealth = this.health - damage;
        if (newHealth < 0) newHealth = 0; // здоровье не может быть отрицательным
        this.health = newHealth;
        entityDie();
    }

    public boolean isAlive() {
        return health > 0;
    }

}
