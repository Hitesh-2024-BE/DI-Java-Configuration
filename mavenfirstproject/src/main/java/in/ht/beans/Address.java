package in.ht.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	@Value("Pune")
	private String city;
	@Value("411027")
	private int pin;

	public String getCity() {
		return city;
	}

	public int getPin() {
		return pin;
	}

}
