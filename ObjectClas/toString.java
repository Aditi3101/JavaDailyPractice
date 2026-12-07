package ObjectClas;

class toString {

	int id;
	String name;

	toString(int id, String name) {
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	@Override
	public boolean equals(Object obj) {

		toString s = (toString) obj;

		return this.id == s.id && this.name.equals(s.name);
	}

	public static void main(String[] args) {

		toString s1 = new toString(101, "Aditi");
		toString s2 = new toString(101, "Aditi");
		System.out.println(s1);
		System.out.println(s2);
		System.out.println("Using equals(): " + s1.equals(s2));
		System.out.println("Using == : " + (s1 == s2));
	}
}