public class UserService {

    public User findUser(String username) throws Exception {
        String query = "SELECT * FROM users WHERE username = '" + username + "'";
        return database.executeQuery(query);
    }
}
