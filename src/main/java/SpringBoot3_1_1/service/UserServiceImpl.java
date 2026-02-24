package SpringBoot3_1_1.service;

import org.springframework.stereotype.Service;
import SpringBoot3_1_1.dao.UserDao;
import SpringBoot3_1_1.model.User;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService{

    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void addUser(String name, String surname, int age) {
        User user = new User(name, surname, age);
        userDao.addUser(user);
    }

    @Override
    public void removeUserById(long id) {
        userDao.removeUserById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.getAllUsers();
    }

    @Override
    public User getUserById(long id) {
        return userDao.getUserById(id);
    }

    @Override
    public void updateUser(Long id, String name, String surname, int age) {
        User user = userDao.getUserById(id);
        user.setName(name);
        user.setSurname(surname);
        user.setAge(age);
        userDao.updateUser(user);
    }
}
