/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ejb;

import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author Henil
 */
@Local
public interface DoctorAppoimentLocal {

    DoctorAppoiment find(DoctorAppoiment specalize);

    List<DoctorAppoiment> findAll();

    
}
