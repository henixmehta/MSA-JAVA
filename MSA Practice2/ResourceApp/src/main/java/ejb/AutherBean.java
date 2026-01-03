/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import entity.AutherTable;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author Henil
 */
@Stateless
public class AutherBean implements AutherBeanLocal {

    @PersistenceContext(unitName = "mypu")
    EntityManager em;

    @Override
    public void addAuther(AutherTable auth) {
        em.persist(auth);
    }

    @Override
    public List<AutherTable> getAllAuther() {
        List<AutherTable> auth = em.createNamedQuery("AutherTable.findAll").getResultList();
        return auth;
    }

    @Override
    public void updateAuther(AutherTable auth) {
        em.merge(auth);
    }

    @Override
    public void deleteAuther(Integer userId) {
        AutherTable auth = em.find(AutherTable.class, userId);
        em.remove(auth);
    }
}
