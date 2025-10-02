import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {
            /* ZooManagement ZooManagement = new ZooManagement();
            Scanner input = new Scanner(System.in);
            System.out.println("nbrCages: ");
            ZooManagement.nbrCages = input.nextInt();
            System.out.println("zooName: ");
            ZooManagement.zooName = input.next();
            System.out.println(ZooManagement.zooName + " Comport " + ZooManagement.nbrCages + " cages ");
            System.out.println(ZooManagement);*/

            Animal animal = new Animal();
            animal.family="chien";
            animal.name="loulou";
            animal.age=2;
            animal.isMammal=true;

            System.out.println(animal);

            Zoo zoo = new Zoo();
            zoo.name="frigia";
            zoo.city="bouficha";
            zoo.nbrCages=700;

            System.out.println(zoo);
        }

        Animal animal2 = new Animal(family:"chat", name:"michou", isMammal:"true");
        System.out.println(animal2);

        Zoo Zoo2 =new Zoo( name:"belvedre",  city="sousse",  nbrCages="300" );
        System.out.println(zoo2);
}