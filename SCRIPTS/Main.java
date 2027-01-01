import java.util.Locale;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int userArmySize = 0;
        ArrayList<String> userArmyArrayList = new ArrayList<>();
        int enemyArmySize = 0;
        String unitClassChosen = "";
        System.out.println("==THANK YOU FOR TRYING OUT THE CONFLICT OF NATIONS BATTLE SIMULATOR TO TEST YOUR UNITS IN BATTLE==");
        System.out.println("CURRENTLY CAN ONLY SIMULATE LAND BATTLES");
        System.out.println("ENTER THE SIZE OF YOUR ARMY:");
        userArmySize = input.nextInt();
        System.out.println("ENTER THE SIZE OF THE ENEMY'S ARMY:");
        enemyArmySize = input.nextInt();

        for (int i = 0; i < userArmySize; i++) {
            System.out.println("==ENTER YOUR UNITS==");
            System.out.println("1. Soft");
            System.out.println("2. Hard");
            System.out.println("3. Support");
            System.out.println("4. Exit");

            unitClassChosen = input.next().toLowerCase().trim();;
            if (unitClassChosen.equals("1")) {
                Soft soft = new Soft("Soft", 0, 0, 0, userArmyArrayList, userArmySize);
                soft.chooseUnit(input);

            }
        }
    }
}