/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Henil
 */
@Entity
@Table(name = "doctor_appoiment")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DoctorAppoiment.findAll", query = "SELECT d FROM DoctorAppoiment d"),
    @NamedQuery(name = "DoctorAppoiment.findById", query = "SELECT d FROM DoctorAppoiment d WHERE d.id = :id"),
    @NamedQuery(name = "DoctorAppoiment.findByName", query = "SELECT d FROM DoctorAppoiment d WHERE d.name = :name"),
    @NamedQuery(name = "DoctorAppoiment.findByAddress", query = "SELECT d FROM DoctorAppoiment d WHERE d.address = :address"),
    @NamedQuery(name = "DoctorAppoiment.findBySpecialization", query = "SELECT d FROM DoctorAppoiment d WHERE d.specialization = :specialization"),
    @NamedQuery(name = "DoctorAppoiment.findByFromtime", query = "SELECT d FROM DoctorAppoiment d WHERE d.fromtime = :fromtime"),
    @NamedQuery(name = "DoctorAppoiment.findByTotime", query = "SELECT d FROM DoctorAppoiment d WHERE d.totime = :totime")})
public class DoctorAppoiment implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Size(max = 50)
    @Column(name = "name")
    private String name;
    @Size(max = 45)
    @Column(name = "address")
    private String address;
    @Size(max = 45)
    @Column(name = "specialization")
    private String specialization;
    @Column(name = "fromtime")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fromtime;
    @Column(name = "totime")
    @Temporal(TemporalType.TIMESTAMP)
    private Date totime;

    public DoctorAppoiment() {
    }

    public DoctorAppoiment(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Date getFromtime() {
        return fromtime;
    }

    public void setFromtime(Date fromtime) {
        this.fromtime = fromtime;
    }

    public Date getTotime() {
        return totime;
    }

    public void setTotime(Date totime) {
        this.totime = totime;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DoctorAppoiment)) {
            return false;
        }
        DoctorAppoiment other = (DoctorAppoiment) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.DoctorAppoiment[ id=" + id + " ]";
    }
    
}
