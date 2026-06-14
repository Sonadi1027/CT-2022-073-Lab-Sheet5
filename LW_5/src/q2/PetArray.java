package q2;

import q1.Cat;
import q1.Dog;
import q1.Pet;

import java.util.ArrayList;
import java.util.Scanner;

public class PetArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Pet> pets = new ArrayList<>();

        while(true) {

            System.out.print("Enter pet name: ");
            String name = sc.nextLine();

            if(name.equalsIgnoreCase("STOP")) {
                break;
            }

            System.out.print("Enter pet type (c/d): ");
            char type = sc.nextLine().charAt(0);

            if(type == 'c') {

                Cat cat = new Cat();
                cat.setName(name);

                pets.add(cat);

            }
            else if(type == 'd') {

                Dog dog = new Dog();
                dog.setName(name);

                pets.add(dog);
            }
        }

        System.out.println("\nPet List:");

        for(Pet p : pets) {

            if(p instanceof Cat) {
                System.out.println(p.getName() + " - Cat");
            }
            else if(p instanceof Dog) {
                System.out.println(p.getName() + " - Dog");
            }
        }

        sc.close();
    }
}