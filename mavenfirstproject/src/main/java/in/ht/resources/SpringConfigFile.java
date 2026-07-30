package in.ht.resources;
import org.springframework.context.annotation.Primary;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;

import in.ht.beans.Subject;
import in.ht.beans.student;

@Configuration
//@ComponentScan("in.ht.beans")
@ComponentScan(basePackages = {"in.ht.beans"})

public class SpringConfigFile {
	
	 @Bean
	    public Subject subject() {

	        Subject s = new Subject();

	        s.setSubjects(Arrays.asList(
	                "Java",
	                "Spring",
	                "Hibernate",
	                "MySQL"));

	        return s; }
	        
	 @Bean
	    public Subject subject1() {

	        Subject s = new Subject();

	        s.setSubjects(Arrays.asList(
	                "science",
	                "maths",
	                "History",
	                "biology"));

	        return s; }
	        

	        /*
	@Primary
	@Bean
	public student std() {
		student d=new student();
		
		d.setMarks(4);
		d.setName("hitesh");
		d.setRoll(1);
		return d;
	}
	
	@Bean("gull")
	public student stdsd() {
		student d=new student();
		
		d.setMarks(43);
		d.setName("teshu");
		d.setRoll(6);
		return d;
	} */
}
