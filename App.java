package klu.Spring_DI_Skill_4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
  public static void main(String[] args) {
    System.out.println("Hello World!");
    ApplicationContext con=new ClassPathXmlApplicationContext("ApplicationContex.xml");
    Student s1=(Student) con.getBean("student1");
    System.out.println(s1);
    //ApplicationContext context = new AnnotationConfigApplicationContext(App_Config.class);
    //Student s1=(Student) context.getBean(Student.class);
    //System.out.println(s1);
    
  }
}
