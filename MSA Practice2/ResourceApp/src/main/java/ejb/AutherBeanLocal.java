/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import entity.AutherTable;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author Henil
 */
@Local
public interface AutherBeanLocal {

    void addAuther(AutherTable auth);

    List<AutherTable> getAllAuther();

    void updateAuther(AutherTable auth);

    void deleteAuther(Integer userId);

}
