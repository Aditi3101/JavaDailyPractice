package ObjectClas;

class hashCode {

    int id;
    String name;

    hashCode(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        return id;
    }

    public static void main(String[] args) {

    	hashCode s1 = new hashCode(101, "Aditi");
    	hashCode s2 = new hashCode(102, "Rahul");

        System.out.println("HashCode of s1: " + s1.hashCode());
        System.out.println("HashCode of s2: " + s2.hashCode());
    

        // equals()
        System.out.println("Using equals(): " + s1.equals(s2));

        // ==
        System.out.println("Using == : " + (s1 == s2));
    }
}