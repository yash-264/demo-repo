package School.Management.System.example.School.Management.System.Entity;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignIn {


    @NonNull
    private String email;

    @NonNull
    private String Password;

    public @NonNull String getEmail() {
        return email;
    }

    public void setEmail(@NonNull String email) {
        this.email = email;
    }

    public @NonNull String getPassword() {
        return Password;
    }

    public void setPassword(@NonNull String password) {
        Password = password;
    }
}
