package se.iths.lw.labjakartaee10.web;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import se.iths.lw.labjakartaee10.entity.AppUser;
import se.iths.lw.labjakartaee10.service.AppUserService;

@Named
@RequestScoped
public class LoginBean {

    private String username;
    private String password;

    @Inject
    AppUserService appUserService;

    @Inject
    SessionBean sessionBean;

    public String login(){
        AppUser appUser = appUserService.login(username, password);

        if(appUser == null){
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Wrong username or password."));
            return null;
        }

        sessionBean.setLoggedInUser(appUser);

        return "/chat.xhtml?faces-redirect=true";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
