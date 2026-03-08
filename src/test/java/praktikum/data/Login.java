package praktikum.data;

import lombok.AllArgsConstructor;
import lombok.Data;

// Класс для логина пользователем
@Data
@AllArgsConstructor
public class Login {

    private String email;
    private String password;
}