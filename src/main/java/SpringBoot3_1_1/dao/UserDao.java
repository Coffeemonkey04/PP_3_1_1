package SpringBoot3_1_1.dao;

import SpringBoot3_1_1.model.User;

import java.util.List;

public interface UserDao {

    void addUser(User user);

    void removeUserById(long id);

    List<User> getAllUsers();

    User getUserById(long id);

    void updateUser(User user);
}
