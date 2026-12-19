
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
