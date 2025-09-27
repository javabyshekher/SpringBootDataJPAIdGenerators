package in.ashokit.runner;

import in.ashokit.entity.Student;
import in.ashokit.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Component
public class MyRunner implements ApplicationRunner {
    @Autowired
    StudentService studentService;


    @Override
    public void run(ApplicationArguments args) throws Exception {
        // call save()
        Student student1 = new Student();
        student1.setStudentName("ALLEN");
        student1.setMarks(600);
        helper(student1);

        Student student2 = new Student();
        student2.setStudentName("ALBERTA");
        student2.setMarks(700);
        helper(student2);
    }

    public void helper(Student student) {
        Student student1AfterSave = studentService.save(student);
        System.out.println(student1AfterSave);
    }
}
