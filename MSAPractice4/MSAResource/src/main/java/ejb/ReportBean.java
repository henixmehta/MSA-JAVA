/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import entity.CategoryTbl;
import entity.ProductTbl;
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
    public List<CategoryTbl> getCategory() {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        return em.createNamedQuery("CategoryTbl.findAll", CategoryTbl.class).getResultList();
    }

    @Override
    public List<ProductTbl> getProduct() {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        return em.createNamedQuery("ProductTbl.findAll", ProductTbl.class).getResultList();

    }

    @Override
    public List<ProductTbl> getProductByCategory(int cid) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

        return em.createQuery("SELECT p FROM ProductTbl p WHERE p.categoryId.id = :cid", ProductTbl.class)
                .setParameter("cid", cid)
                .getResultList();

    }

    @Override
    public List<ProductTbl> getProductByProductName(int name) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        return em.createNamedQuery("ProductTbl.findByTitle", ProductTbl.class)
                .setParameter("title", name)
                .getResultList();

    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
