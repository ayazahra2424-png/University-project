
package edu.zuj.week9.lactuer1oop;


public class AnimalTest {
    public static void main(String[] args) {
        cat c=new cat();
        c.setName("Ronyy");
        c.eat();
        c.jump();
        c.walk();
        c.makeSound();
        
        
        Dog d=new Dog();
        d.setName("jak");
        d.eat();
        d.jump();
        d.walk();
        d.makeSound();
    }
}
