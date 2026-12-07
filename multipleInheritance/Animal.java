package multipleInheritance;

class Animal implements Walk, Swim {

    @Override
    public void walk() {
        System.out.println("Animal can walk.");
    }

    @Override
    public void swim() {
        System.out.println("Animal can swim.");
    }
}
