package praktikum.data;

import lombok.AllArgsConstructor;
import lombok.Data;

// Класс для создания пользователя
@Data
@AllArgsConstructor
public class User {

    private String email;
    private String password;
    private String name;
}