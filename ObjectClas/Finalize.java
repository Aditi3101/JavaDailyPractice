package ObjectClas;

class Finalize {

	int a = 10;
	int id;
	String name;

	Finalize(int id, String name) {
		this.id = id;
		this.name = name;
	}

	Finalize() {

	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println("Object Destroyed");
	}

	public static void main(String[] args) {

		Finalize s1 = new Finalize(101, "Aditi");

		Finalize s3 = new Finalize();

		System.out.println("Objects created");

		System.out.println(s3.a);
		System.out.println(new Finalize().a);

		new Finalize();//Derefrence object destroy karto

		Finalize s2 = new Finalize(102, "Rahul");
		s2 = null;

		System.gc();

	}
}