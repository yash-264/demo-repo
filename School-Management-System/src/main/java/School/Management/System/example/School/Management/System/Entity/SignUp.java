package School.Management.System.example.School.Management.System.Entity;


import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SignUp {
    

    @NonNull
    private String email;

    private String name;

    private String mobnumber;

    @NonNull
    private String password;


}
