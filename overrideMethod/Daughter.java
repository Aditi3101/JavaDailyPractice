package overrideMethod;



public class Daughter extends Father {

    @Override
    protected void vehicle() {
        System.out.println("Daughter : Scooty");
    }

    @Override
    void home() {
        System.out.println("Daughter : Flat");
    }

    @Override
    public void surname() {
        System.out.println("Daughter : Chavan");
    }
}