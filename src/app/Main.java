package app;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
      UserRepository userRepository = new UserRepository();

      // Check user by ID
      Optional<User> user_id = userRepository.findUserById(1);
      user_id.ifPresent(user -> System.out.println("1) User with this ID is present: " + user));

      User defaultUser = userRepository.findUserById(99)
              .orElse(new User(0, "Guest", "guest@example.com"));
      System.out.println("2) User not found (ID=99), returning default: " + defaultUser);

      /*  Available emails:
      * 1) oleg@gmail.com
      * 2) maks@gmail.com
      * 3) olekskiy@gmail.com
      * */
      Optional<User> user_email = userRepository.findUserByEmail("olekskiy@gmail.com");
      user_email.ifPresent(user -> System.out.println("3) User with this EMAIL is present: " + user));

      userRepository.findAllUsers()
              .ifPresent(list -> System.out.println("4) Users found in the list: " + list.size()));
    }
}
