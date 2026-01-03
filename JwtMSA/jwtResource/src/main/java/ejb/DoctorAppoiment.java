/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author Henil
 */
@Stateless
public class DoctorAppoiment implements DoctorAppoimentLocal {

    @PersistenceContext(unitName = "mypu")
    EntityManager em;

    @Override
    public DoctorAppoiment find(DoctorAppoiment specalize) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<DoctorAppoiment> findAll() {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        List<DoctorAppoiment> docs = em.createNamedQuery("DoctorAppoiment.findAll").getResultList();
        return docs;
    }

}
