package overrideMethod;


public class Father extends GrandFather {

    @Override
    protected void vehicle() {
        System.out.println("Father : SUV");
    }

    @Override
    void home() {
        System.out.println("Father : 2 Bungalows");
    }

    @Override
    public void surname() {
        System.out.println("Father : Chavan");
    }
}
