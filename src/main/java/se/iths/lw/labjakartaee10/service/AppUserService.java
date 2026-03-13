package se.iths.lw.labjakartaee10.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import se.iths.lw.labjakartaee10.entity.AppUser;
import se.iths.lw.labjakartaee10.repository.AppUserRepository;

import java.util.List;

@ApplicationScoped
public class AppUserService {
    private AppUserRepository appUserRepository;

    public AppUserService(){

    }
    @Inject
    public AppUserService(AppUserRepository appUserRepository){

        this.appUserRepository = appUserRepository;
    }

    @Transactional
    public AppUser save(AppUser appUser) {

        return appUserRepository.save(appUser);
    }

    public List<AppUser> getAllUsers(){

        return appUserRepository.findAll();
    }

    public AppUser login(String username, String password) {
        AppUser appUser = appUserRepository.findByUsername(username);

        if( appUser == null) {
            return null;
        }

        if (!appUser.getPassword().equals(password)){
            return null;
        }

        return appUser;
    }

}
