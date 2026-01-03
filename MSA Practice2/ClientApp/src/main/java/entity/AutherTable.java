/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author Henil
 */
@Entity
@Table(name = "auther_table")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "AutherTable.findAll", query = "SELECT a FROM AutherTable a"),
    @NamedQuery(name = "AutherTable.findById", query = "SELECT a FROM AutherTable a WHERE a.id = :id"),
    @NamedQuery(name = "AutherTable.findByName", query = "SELECT a FROM AutherTable a WHERE a.name = :name"),
    @NamedQuery(name = "AutherTable.findByDob", query = "SELECT a FROM AutherTable a WHERE a.dob = :dob"),
    @NamedQuery(name = "AutherTable.findByPhone", query = "SELECT a FROM AutherTable a WHERE a.phone = :phone")})
public class AutherTable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 45)
    @Column(name = "name")
    private String name;
    @Column(name = "dob")
    @Temporal(TemporalType.DATE)
    private Date dob;
    @Column(name = "phone")
    private Integer phone;
    @OneToMany(mappedBy = "autherId")
    private Collection<BookTable> bookTableCollection;

    public AutherTable() {
    }

    public AutherTable(Integer id) {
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

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public Integer getPhone() {
        return phone;
    }

    public void setPhone(Integer phone) {
        this.phone = phone;
    }

    @XmlTransient
    public Collection<BookTable> getBookTableCollection() {
        return bookTableCollection;
    }

    public void setBookTableCollection(Collection<BookTable> bookTableCollection) {
        this.bookTableCollection = bookTableCollection;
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
        if (!(object instanceof AutherTable)) {
            return false;
        }
        AutherTable other = (AutherTable) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.AutherTable[ id=" + id + " ]";
    }
    
}
