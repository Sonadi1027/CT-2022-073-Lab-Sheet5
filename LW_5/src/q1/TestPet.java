package q1;

public class TestPet {
    public static void main(String[] args){
        Dog dog = new Dog();
        dog.setName("Max");

        Cat cat = new Cat();
        cat.setName("Kitty");

        System.out.println("Dog Name: "+ dog.getName());
        System.out.println("Dog Sound:"+dog.speak());

        System.out.println();

        System.out.println("Cat Name: "+cat.getName());
        System.out.println("Cat Sound: "+cat.speak());
    }
}
