package in.ht.beans;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Subject {

	private List<String> subjects;

	public List<String> getSubjects() {
		return subjects;
	}

	public void setSubjects(List<String> subjects) {
		this.subjects = subjects;
	}

	public void display() {
		System.out.println("Subjects:");
		for (String s : subjects) {
			System.out.println(s);
		}
	}

}
