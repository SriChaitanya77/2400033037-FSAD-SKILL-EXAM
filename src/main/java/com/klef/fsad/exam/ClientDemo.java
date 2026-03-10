package com.klef.fsad.exam;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory f = new Configuration()
.configure()
.addAnnotatedClass(Project.class)
.buildSessionFactory();

Session s = f.openSession();
Transaction t = s.beginTransaction();

Project p = new Project();
p.name="James";
p.description="Skill Exam Project";
p.date="10-03-2026";
p.status="Active";

s.save(p);
t.commit();

Project x = s.get(Project.class,p.id);

System.out.println(x.name);

s.close();
f.close();
}
}
