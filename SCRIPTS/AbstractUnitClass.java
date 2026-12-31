import java.util.Scanner;
public abstract class AbstractUnitClass {
    private String name;
    private double health;
    private double  softDamage;
    private double hardDamage;
    AbstractUnitClass(String name, double health, double softDamage, double hardDamage ) {
        this.name = name;
        this.health = health;
        this.softDamage = softDamage;
        this.hardDamage = hardDamage;
    }
    public abstract void chooseUnit(Scanner input);
}