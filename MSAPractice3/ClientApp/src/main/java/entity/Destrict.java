/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;


import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author Henil
 */public class Destrict implements Serializable {
    private static final long serialVersionUID = 1L;  
    private Integer distId;
    private String distName;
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
