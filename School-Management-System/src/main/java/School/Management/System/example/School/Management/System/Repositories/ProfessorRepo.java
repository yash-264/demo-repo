package School.Management.System.example.School.Management.System.Repositories;

import School.Management.System.example.School.Management.System.Entity.Professor;
import School.Management.System.example.School.Management.System.Entity.Student;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProfessorRepo extends MongoRepository<Professor,ObjectId> {


    Professor findProfessorByemail (String email);


}
