/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import entity.Destrict;
import entity.Land;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author Henil
 */
@Stateless
public class ReportBean implements ReportBeanLocal {

    @PersistenceContext(unitName = "mypu")
    EntityManager em;

    @Override
    public List<Destrict> getDestricts() {
        // throw new UnsupportedOperationException("Not supported yet."); // Generated
        // from
        // nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        List<Destrict> dist = em.createNamedQuery("Destrict.findAll").getResultList();
        return dist;
    }

    @Override
    public List<Land> getFertileLabdByDestrict(int districtid) {
        // throw new UnsupportedOperationException("Not supported yet."); // Generated
        // from
        // nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        // return em.createQuery("SELECT l FROM Land l WHERE l.dId.distId = :districtid
        // and l.quality = :quality", Land.class)
        // .getParameter("districtid", districtid)
        // .getParameter("quality", "fertile")
        // .getResultList();
        return em.createQuery(
                "SELECT l FROM Land l WHERE l.dId.distId = :districtId AND l.quality = :quality", Land.class)
                .setParameter("districtId", districtid)
                .setParameter("quality", "Fertile")
                .getResultList();

    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
