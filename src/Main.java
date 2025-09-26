import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {
            ZooManagement ZooManagement = new ZooManagement();
            Scanner input = new Scanner(System.in);
            System.out.println("nbrCages: ");
            ZooManagement.nbrCages = input.nextInt();
            System.out.println("zooName: ");
            ZooManagement.zooName = input.next();
            System.out.println(ZooManagement.zooName + " Comport " + ZooManagement.nbrCages + " cages ");
            System.out.println(ZooManagement);
        }
}