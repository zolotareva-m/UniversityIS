import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
	private List<Course> courses = new ArrayList<>();

	public void addCourse(Course c) {
		courses.add(c);
	}

	public List<Course> getCourses() {
		return courses;
	}

	public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email, fieldOfStudy);
	}
}