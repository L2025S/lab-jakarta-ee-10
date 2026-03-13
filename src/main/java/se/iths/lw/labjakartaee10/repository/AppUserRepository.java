package se.iths.lw.labjakartaee10.repository;

import se.iths.lw.labjakartaee10.entity.AppUser;

import java.util.List;

public interface AppUserRepository {

    AppUser save(AppUser appUser);
    List<AppUser> findAll();
    AppUser findByUsername(String username);
}
