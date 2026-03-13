package se.iths.lw.labjakartaee10.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import se.iths.lw.labjakartaee10.entity.AppUser;
import java.util.List;

@ApplicationScoped
public class AppUserRepositoryImpl implements AppUserRepository {

    @PersistenceContext(unitName="neon_database")
    private EntityManager entityManager;


    @Override
    public AppUser save(AppUser appUser) {
        entityManager.persist(appUser);
        return appUser;
    }

    @Override
    public List<AppUser> findAll() {
        return entityManager.createQuery("SELECT a FROM AppUser a", AppUser.class)
                .getResultList();
    }

    @Override
    public AppUser findByUsername(String username) {
        try {
            return entityManager.createQuery("SELECT u FROM AppUser u WHERE u.username = :username", AppUser.class)
                    .setParameter("username", username)
                    .getSingleResult();
            } catch (Exception e){
            return null;
        }
    }
}
