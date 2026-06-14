package q4

import q1.Cat;
import q1.Dog;
import q1.Pet;

import java.util.ArrayList;
import java.util.Scanner;

public class PetInfo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Pet> pets = new ArrayList<>();

        while (true) {

            System.out.print("Enter pet name (STOP to finish): ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("STOP")) {
                break;
            }

            System.out.print("Enter pet type (c = Cat, d = Dog): ");
            char type = sc.nextLine().charAt(0);

            if (type == 'c' || type == 'C') {

                Cat cat = new Cat();
                cat.setName(name);

                System.out.print("Enter coat color: ");
                String color = sc.nextLine();

                cat.setCoatColor(color);

                pets.add(cat);

            } else if (type == 'd' || type == 'D') {

                Dog dog = new Dog();
                dog.setName(name);

                System.out.print("Enter weight: ");
                double weight = sc.nextDouble();
                sc.nextLine();

                dog.setWeight(weight);

                pets.add(dog);

            } else {

                System.out.println("Invalid pet type!");
            }
        }

        System.out.println("\n===== CATS =====");

        for (Pet p : pets) {

            if (p instanceof Cat) {

                Cat c = (Cat) p;

                System.out.println(
                        "Name: " + c.getName()
                                + ", Type: Cat"
                                + ", Coat Color: " + c.getCoatColor()
                );
            }
        }

        System.out.println("\n===== DOGS =====");

        for (Pet p : pets) {

            if (p instanceof Dog) {

                Dog d = (Dog) p;

                System.out.println(
                        "Name: " + d.getName()
                                + ", Type: Dog"
                                + ", Weight: " + d.getWeight()
                );
            }
        }

        sc.close();
    }
}