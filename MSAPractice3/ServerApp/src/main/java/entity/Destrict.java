/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author Henil
 */
@Entity
@Table(name = "destrict")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Destrict.findAll", query = "SELECT d FROM Destrict d"),
    @NamedQuery(name = "Destrict.findByDistId", query = "SELECT d FROM Destrict d WHERE d.distId = :distId"),
    @NamedQuery(name = "Destrict.findByDistName", query = "SELECT d FROM Destrict d WHERE d.distName = :distName")})
public class Destrict implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "dist_id")
    private Integer distId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "dist_name")
    private String distName;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "dId")
    private Collection<Land> landCollection;

    public Destrict() {
    }

    public Destrict(Integer distId) {
        this.distId = distId;
    }

    public Destrict(Integer distId, String distName) {
        this.distId = distId;
        this.distName = distName;
    }

    public Integer getDistId() {
        return distId;
    }

    public void setDistId(Integer distId) {
        this.distId = distId;
    }

    public String getDistName() {
        return distName;
    }

    public void setDistName(String distName) {
        this.distName = distName;
    }

    @JsonbTransient
    public Collection<Land> getLandCollection() {
        return landCollection;
    }

    public void setLandCollection(Collection<Land> landCollection) {
        this.landCollection = landCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (distId != null ? distId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Destrict)) {
            return false;
        }
        Destrict other = (Destrict) object;
        if ((this.distId == null && other.distId != null) || (this.distId != null && !this.distId.equals(other.distId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.Destrict[ distId=" + distId + " ]";
    }
    
}
