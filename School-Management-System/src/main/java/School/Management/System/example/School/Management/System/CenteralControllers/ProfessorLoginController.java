package School.Management.System.example.School.Management.System.CenteralControllers;


import School.Management.System.example.School.Management.System.Entity.Professor;
import School.Management.System.example.School.Management.System.Entity.SignIn;
import School.Management.System.example.School.Management.System.Services.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class ProfessorLoginController {

    @Autowired
    private ProfessorService professorService;

    @PostMapping("/professor")
    public ResponseEntity<?> login(SignIn signIn){


        Professor professor=professorService.findProfessorbyemail(signIn.getEmail());

        if(professor != null){

            return new ResponseEntity<>("login Successful", HttpStatus.OK);
        }else {

            return new ResponseEntity<>("Professor email not exist please signup", HttpStatus.NOT_FOUND);
        }


    }
}
