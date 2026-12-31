import java.util.ArrayList;
import java.util.Scanner;
public class Soft extends  AbstractUnitClass {
    Scanner input = new Scanner(System.in);
    private ArrayList<String> userArmyArrayList = new ArrayList<>();
    String choice;
    int unitAmount;
    Soft(String name, double health, double softDamage, double hardDamage ) {
        super(name, health, softDamage, hardDamage); // call parent constructor
    }
    @Override
    public  void chooseUnit(Scanner input ){
        System.out.println("==SOFT UNIT CHOSEN==");
        System.out.println("1. Motorized Infantry");
        System.out.println("2. Mechanized Infantry ");
         choice = input.next();
         //conditionals to add infantry units to player Array
        switch (choice) {
            case "1" -> {
                System.out.println("MOTORIZED INFANTRY SELECTED");
                System.out.println("Amount of motorized infantry: ");
                unitAmount = input.nextInt();
                for (int i = 0; i < unitAmount; i++) {
                    userArmyArrayList.add("Motorized Infantry");
                }
                System.out.println("ARMY CURRENTLY CONSIST OF: " + userArmyArrayList);

            }
            case "2" -> {
                System.out.println("MECHANIZED INFANTRY");
                System.out.println("Amount of Mechanized infantry: ");
                unitAmount = input.nextInt();
                for (int i = 0; i < unitAmount; i++) {
                    userArmyArrayList.add("Motorized Infantry");
                }
                System.out.println("ARMY CURRENTLY CONSIST OF: " + userArmyArrayList);
            }

        }
    }
}
