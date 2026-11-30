package School.Management.System.example.School.Management.System.Services;


import School.Management.System.example.School.Management.System.Entity.SignUp;
import School.Management.System.example.School.Management.System.Entity.Student;
import School.Management.System.example.School.Management.System.Repositories.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {


    @Autowired
    private StudentRepo studentRepo;


    private static final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();


    public void saveNewStudent(Student student){

        student.setPassword(passwordEncoder.encode(student.getPassword()));
        studentRepo.save(student);
    }



    public Student findStudentbyemail(String email){

        return studentRepo.findStudentByemail(email);
    }

}
