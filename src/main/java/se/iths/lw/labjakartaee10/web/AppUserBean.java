package se.iths.lw.labjakartaee10.web;



import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import se.iths.lw.labjakartaee10.entity.AppUser;
import se.iths.lw.labjakartaee10.service.AppUserService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class AppUserBean implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private String password;

    @Inject
    private AppUserService appUserService;

    public AppUserBean(){

    }

    // Getter & Setter

    public String getUsername(){

        return username;
    }

    public void setUsername(String username) {

        this.username = username;
    }

    public String getPassword(){

        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Get all the app users.
    public List<AppUser> getAllUsers(){

        return appUserService.getAllUsers();
    }

    // Save a new app user.
    public void saveUser( ){
        appUserService.save(new AppUser(username, password));

        //Clear the filed after saving.
        username = "";
        password = "";
    }
}
