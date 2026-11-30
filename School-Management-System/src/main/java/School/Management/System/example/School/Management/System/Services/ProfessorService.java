package School.Management.System.example.School.Management.System.Services;

import School.Management.System.example.School.Management.System.Entity.Professor;
import School.Management.System.example.School.Management.System.Entity.Student;
import School.Management.System.example.School.Management.System.Repositories.ProfessorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class ProfessorService {


    @Autowired
    private ProfessorRepo professorRepo;


    private static final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();


    public void saveNewProfessor(Professor professor){

        professor.setPassword(passwordEncoder.encode(professor.getPassword()));
        professorRepo.save(professor);
    }



    public Professor findProfessorbyemail(String email){

        return professorRepo.findProfessorByemail(email);
    }
}
