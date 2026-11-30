package School.Management.System.example.School.Management.System.Repositories;

import School.Management.System.example.School.Management.System.Entity.Student;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepo extends MongoRepository<Student,ObjectId> {

    Student findStudentByemail (String email);
}
