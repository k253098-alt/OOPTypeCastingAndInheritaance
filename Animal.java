package Lab06Task05;

public class Animal {
    void sound(){
        System.out.println("Animal makes sound.");
    }
}

class Dog extends Animal {
    void sound(){
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal {
    void sound(){
        System.out.println("Cat meows.");
    }
}

class Main {
    public static void main(String[] args){

        //Store objects of Dog and Cat in Animal references
        Animal c = new Cat();
        Animal d = new Dog();

        c.sound();
        d.sound();
    }
}