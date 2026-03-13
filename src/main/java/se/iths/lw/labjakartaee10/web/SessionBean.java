package se.iths.lw.labjakartaee10.web;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import se.iths.lw.labjakartaee10.entity.AppUser;

import java.io.Serializable;

@SessionScoped
@Named
public class SessionBean implements Serializable {
    private AppUser loggedInUser;

    public AppUser getLoggedInUser(){
        return loggedInUser;
    }

    public void setLoggedInUser(AppUser loggedInUser) {
        this.loggedInUser = loggedInUser;
    }

    public boolean isLoggedIn(){
        return loggedInUser != null;
    }

    public String logout(){
        loggedInUser = null;
        return "/login.xhtml?faces-redirect=true";
    }
}
