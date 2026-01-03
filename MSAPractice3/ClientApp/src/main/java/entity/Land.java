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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author Henil
 */
@Entity
@Table(name = "land")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Land.findAll", query = "SELECT l FROM Land l"),
    @NamedQuery(name = "Land.findById", query = "SELECT l FROM Land l WHERE l.id = :id"),
    @NamedQuery(name = "Land.findByPlotNo", query = "SELECT l FROM Land l WHERE l.plotNo = :plotNo"),
    @NamedQuery(name = "Land.findByArea", query = "SELECT l FROM Land l WHERE l.area = :area"),
    @NamedQuery(name = "Land.findByPerson", query = "SELECT l FROM Land l WHERE l.person = :person"),
    @NamedQuery(name = "Land.findByQuality", query = "SELECT l FROM Land l WHERE l.quality = :quality")})
public class Land implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "plot_no")
    private int plotNo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "area")
    private String area;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "person")
    private String person;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "quality")
    private String quality;
    @JoinColumn(name = "d_id", referencedColumnName = "dist_id")
    @ManyToOne(optional = false)
    private Destrict dId;
    @JoinColumn(name = "v_id", referencedColumnName = "village_id")
    @ManyToOne(optional = false)
    private Village vId;

    public Land() {
    }

    public Land(Integer id) {
        this.id = id;
    }

    public Land(Integer id, int plotNo, String area, String person, String quality) {
        this.id = id;
        this.plotNo = plotNo;
        this.area = area;
        this.person = person;
        this.quality = quality;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getPlotNo() {
        return plotNo;
    }

    public void setPlotNo(int plotNo) {
        this.plotNo = plotNo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getPerson() {
        return person;
    }

    public void setPerson(String person) {
        this.person = person;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public Destrict getDId() {
        return dId;
    }

    public void setDId(Destrict dId) {
        this.dId = dId;
    }

    public Village getVId() {
        return vId;
    }

    public void setVId(Village vId) {
        this.vId = vId;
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
        if (!(object instanceof Land)) {
            return false;
        }
        Land other = (Land) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.Land[ id=" + id + " ]";
    }
    
}
