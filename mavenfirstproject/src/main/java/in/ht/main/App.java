package in.ht.main;

import java.util.Scanner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.ht.beans.marks;
import in.ht.beans.student;
import in.ht.resources.SpringConfigFile;


public class App {
	public static void main(String[] args) {
		ApplicationContext con = new AnnotationConfigApplicationContext(SpringConfigFile.class);
		 Scanner sc = new Scanner(System.in);
		 
		student d=  con.getBean(student.class);
		
		/*student v= (student) con.getBean("student");
		v.display(); */
		
		/* student o= (student) con.getBean("gull");
		 * o.display(); */
		
		 marks m = con.getBean(marks.class);
		System.out.print("Enter Marks : ");
        m.setMark(sc.nextInt());

        d.display();

        sc.close();
	}
}

    