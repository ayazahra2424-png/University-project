
package edu.zuj.week9.lactuer1oop;


public class Animal {
    private String name;

    public Animal() {
    }

    public Animal(String name) {
        this.name = name;
    }
   public void eat(){
       System.out.println(name+" is eating");
   }
          public void jump(){
       System.out.println(name+" is jumping");
          }
          public void walk(){
       System.out.println(name+" is walking");
          }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Animal{" + "name=" + name + '}';
    }
      
}
package edu.zuj.week9.lactuer1oop;

public class cat extends Animal {
    public void makeSound(){
        System.out.println(getName() +" Mew Mew");
    }
}
package edu.zuj.week9.lactuer1oop;


public class Dog extends Animal {
    public void makeSound(){
        System.out.println(getName()+ " How How");
    }
}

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
