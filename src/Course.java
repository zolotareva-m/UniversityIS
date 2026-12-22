public class Course {

	public String name;
	public int id;
	public float hours;

	public int getId() {
		return this.id;
	}

	public String getName() {
		return this.name;
	}

	public float getHours() {
		return this.hours;
	}

	/**
	 * 
	 * @param id
	 * @param name
	 * @param hours
	 */
	public Course(int id, String name, float hours) {
		this.id = id;
		this.name = name;
		this.hours = hours;
	}

}