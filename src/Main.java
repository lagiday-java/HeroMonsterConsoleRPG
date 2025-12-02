import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void printFight (Hero hero, Monster monster)
    {
        System.out.println(hero);
        System.out.println("-------------vs-------------");
        System.out.println(monster);
        System.out.println(" \n" + " \n");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        Rules rules = new Rules();
        int monsterHealth = 60;
        int heroHealth = 40;
        String name;
        System.out.print("Перед началом игры впишите имя героя: ");
        name = sc.nextLine();
        System.out.println(" \n" + " \n");
        Hero hero = new Hero(name, heroHealth, 1, 1);
        Monster monster = new Monster("Goblin", monsterHealth, 1);
        System.out.println(rules.getRules());

        boolean jail = false;

        while (hero.isAlive() && monster.isAlive() && !jail) {
            printFight(hero, monster);
            System.out.println("\nВыберите ваше действие:");
            System.out.println("A — атака | D — уворот | W — побег");
            char move = sc.nextLine().charAt(0);
            if (move == 'A' || move == 'a') {
                int damage = hero.criticalAttackPower();
                System.out.println("Герой нанес " + damage + " урона \n");
                monster.takeDamage(damage);
                damage = monster.getAttackPower();
                hero.takeDamage(damage);
                System.out.println("Монстр нанес " + damage + " урона \n");
            } else if (move == 'D' || move == 'd') {
                if (random.nextInt(2) == 0) {
                    System.out.println("Успешный уворот!");
                    int damage = 2;
                    System.out.println("Герой нанес " + damage + " урона \n");
                    monster.takeDamage(damage);
                    damage = 0;
                    hero.takeDamage(damage);
                    System.out.println("Монстр нанес " + damage + " урона \n");
                } else {
                    System.out.println("Неудачный уворот!");
                    int damage = 2;
                    System.out.println("Герой нанес " + damage + " урона \n");
                    monster.takeDamage(damage);
                    damage = monster.getAttackPower();
                    hero.takeDamage(damage);
                    System.out.println("Монстр нанес " + damage + " урона \n");
                }
            } else if (move == 'W' || move == 'w') {
                if (random.nextInt(10) == 0) {
                    System.out.println("Побег успешный!");
                    jail = true;
                } else {
                    System.out.println("Побег провалился!");
                    int damage = monster.getAttackPower();
                    hero.takeDamage(damage);
                    System.out.println("Монстр нанес " + damage + " урона \n");
                }

            }
            else {return;}
        }

        if (hero.isAlive() && jail){
            System.out.println("Герой " + hero.getName() + " трусливо убежал, попробуйте снова");
        } else if (hero.isAlive()) {
            System.out.println("Герой " + hero.getName() + " победил монстра, город спасен");
        }
         else if (monster.isAlive()){
            System.out.println("Монстр " + monster.getName() + " убил героя, попробуй снова!");
        }
    }
}