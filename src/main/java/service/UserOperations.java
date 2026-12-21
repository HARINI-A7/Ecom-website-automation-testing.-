package service;

public interface UserOperations {

    boolean register(String username, String password, String email);

    boolean login(String username, String password);

    boolean logout();
}
