package School.Management.System.example.School.Management.System.CenteralControllers;


import School.Management.System.example.School.Management.System.Entity.Professor;
import School.Management.System.example.School.Management.System.Entity.SignIn;
import School.Management.System.example.School.Management.System.Entity.Student;
import School.Management.System.example.School.Management.System.Services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class StudentLoginController {


    @Autowired
    private StudentService studentService;

    @PostMapping("/student")
    public ResponseEntity<?> loginStudent(SignIn signIn){


        Student student=studentService.findStudentbyemail(signIn.getEmail());

        if(student != null){

            return new ResponseEntity<>("Student login Successful", HttpStatus.OK);
        }else {

            return new ResponseEntity<>("Student email not exist please signup", HttpStatus.NOT_FOUND);
        }


    }
}
