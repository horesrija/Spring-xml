package com.example;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Test {
    static void main(){
        Employee e=new Employee();
        e.setEmpno(10);
        e.setEname("Srija");
        e.setProject(new Project(100, "React"));
        IO.println(e.toString());
        IO.println(".....................USING SPRING....................");

        ApplicationContext ctx= new ClassPathXmlApplicationContext( "boot.xml");
        IO.println("core spring container"+ctx);
        Employee e1=(Employee)ctx.getBean("r");
        IO.println(e1.getEname()+"works in the project"+e1.getProject().getProjTech());
        IO.println(".....................USING SPRING WITH COLLECTION....................");
        Manager mm=(Manager) ctx.getBean("m");
        mm.getSkills().forEach(skills->IO.println(skills.toUpperCase()));
        mm.getEmails().forEach(emails->IO.println(emails.toUpperCase()));
        mm.getSalaryDetails().entrySet().forEach(entry -> IO.println(entry.getKey()+""+entry.getValue()) );
        IO.println(".....................USING SPRING WITH JDBC....................");
        Jdbc jj=(Jdbc) ctx.getBean("id3");
        jj.createTable();
    }
}
