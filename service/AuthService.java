package bankingsystem.service;

import bankingsystem.model.User;
import java.io.*;
import java.util.ArrayList;

public class AuthService {

    private ArrayList<User> users = new ArrayList<>();
    private final String FILE_NAME = "users.txt";

    public AuthService() {
        loadUsers();
    }

    private void loadUsers() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 2)
                    users.add(new User(p[0], p[1]));
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error loading users.");
        }
    }

    private void saveUsers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (User u : users)
                pw.println(u.getUsername() + "," + u.getPassword());
        } catch (Exception e) {}
    }

    public boolean signup(String user, String pass) {
        for (User u : users)
            if (u.getUsername().equals(user)) return false;

        users.add(new User(user, pass));
        saveUsers();
        return true;
    }

    public boolean login(String user, String pass) {
        for (User u : users)
            if (u.getUsername().equals(user) && u.getPassword().equals(pass))
                return true;

        return false;
    }
}\