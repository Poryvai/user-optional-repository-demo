package app;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    List<User> users = Arrays.asList(
            new User(1, "Oleg", "oleg@gmail.com"),
            new User(2, "Maksym", "maks@gmail.com"),
            new User(3, "OLeksiy", "olekskiy@gmail.com")
    );

    public Optional<User> findUserById(int id) {
        return users.stream()
              .filter(user -> user.getId() == id)
              .findFirst();
    }

    public Optional<User> findUserByEmail(String email) {
        return users.stream()
                .filter( user -> user.getEmail().equals(email) )
                .findFirst();
    }

    public Optional<List<User>> findAllUsers() {
        return Optional.ofNullable(users);
    }
}
