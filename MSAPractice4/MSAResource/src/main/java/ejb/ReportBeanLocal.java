/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import entity.CategoryTbl;
import entity.ProductTbl;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author Henil
 */
@Local
public interface ReportBeanLocal {

    List<CategoryTbl> getCategory();

    List<ProductTbl> getProduct();

    List<ProductTbl> getProductByCategory(int cid);

    List<ProductTbl> getProductByProductName(int name);

}
