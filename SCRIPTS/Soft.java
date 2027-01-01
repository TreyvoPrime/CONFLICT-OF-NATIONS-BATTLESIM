import java.util.ArrayList;
import java.util.Scanner;
public class Soft extends  AbstractUnitClass {
    Scanner input = new Scanner(System.in);
    private ArrayList<String> userArmyArrayList;
    private int userArmySize;
    String choice;
    int unitAmount;
    Soft(String name, double health, double softDamage, double hardDamage, ArrayList<String>userArmyArrayList, int userArmySize) {
        super(name, health, softDamage, hardDamage); // call parent constructor
        this.userArmyArrayList = userArmyArrayList;
        this.userArmySize = userArmySize;
    }
    @Override
    public  void chooseUnit(Scanner input ){
        System.out.println("==SOFT UNIT CHOSEN==");
        System.out.println("1. Motorized Infantry");
        System.out.println("2. Mechanized Infantry");
        System.out.println("3. Airborne Infantry");
        System.out.println("4. Special Forces");
        System.out.println("5. National Guard");
        System.out.println("6. Mercenary");
        System.out.println("7. Infantry Veteran");
         //conditionals to add infantry units to player Array
        String choice = input.next().trim();
        String unitName = switch (choice) {
            case "1" -> "MOTORIZED INFANTRY";
            case "2" -> "MECHANIZED INFANTRY";
            case "3" -> "AIRBORNE INFANTRY";
            case "4" -> "SPECIAL FORCES";
            case "5" -> "NATIONAL GUARD";
            case "6" -> "MERCENARY";
            case "7" -> "INFANTRY VETERAN";
            default -> null;
        };
        int remaining = userArmySize - userArmyArrayList.size();
        boolean addingUnits = true;
        while (addingUnits) {
            if (choice.equals("7")) {
                unitAmount = 1;
            } else {
                System.out.println("Amount of " + unitName + " (space left: " + remaining + "): ");
                unitAmount = input.nextInt();
            }

            if (unitAmount > 0 && unitAmount <= remaining) {
                for (int i = 0; i < unitAmount; i++) {
                    userArmyArrayList.add(unitName);
                }
                addingUnits = false;
            } else {
                System.out.println("ARMY ENTERED TOO LARGE. Enter 1 to " + remaining + ".");
            }
        }
        System.out.println("ARMY CURRENTLY CONSISTS OF: " + userArmyArrayList);
    }
}
