public abstract class Employee {

	public int ssNo;
	public String name;
	public String email;
	public static int counter;

	public int getSsNo() {
		return this.ssNo;
	}

	public String getName() {
		return this.name;
	}

	public String getEmail() {
		return this.email;
	}

	public static int getCounter() {
		return counter;
	}

}