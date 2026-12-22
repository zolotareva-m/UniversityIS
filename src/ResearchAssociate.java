import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {

	public String fieldOfStudy;
	private List<Project> projects = new ArrayList<>();
	private List<Integer> projectHours = new ArrayList<>();

	public String getFieldOfStudy() {
		return this.fieldOfStudy;
	}

	public void addProject(Project p, int hours) {
		projects.add(p);
		projectHours.add(hours);
	}

	public List<Project> getProjects() {
		return projects;
	}

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
		this.ssNo = ssNo;
		this.name = name;
		this.email = email;
		this.fieldOfStudy = fieldOfStudy;
	}
}