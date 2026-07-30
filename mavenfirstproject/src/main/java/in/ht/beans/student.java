package in.ht.beans;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class student {
	@Value("1")
	private int roll;
	@Value("hitesh")
	private String name;
	@Autowired
	private Address address;
	@Autowired
	private marks mark;
	@Autowired
	@Qualifier("subject1")
	private Subject subject;

	/*
	 * public void setRoll(int roll) { this.roll = roll; } public void
	 * setName(String name) { this.name = name; } public void setAddress(Address
	 * address) { this.address = address; }
	 */
	public void display() {
		System.out.println(name);
		System.out.println(roll);
		System.out.println(address.getCity() + "-" + address.getPin());
		System.out.println(mark.getMark());
		System.out.println(subject.getSubjects());
	}
}
