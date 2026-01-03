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
@Table(name = "category_tbl")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CategoryTbl.findAll", query = "SELECT c FROM CategoryTbl c"),
    @NamedQuery(name = "CategoryTbl.findById", query = "SELECT c FROM CategoryTbl c WHERE c.id = :id"),
    @NamedQuery(name = "CategoryTbl.findByTitle", query = "SELECT c FROM CategoryTbl c WHERE c.title = :title")})
public class CategoryTbl implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 100)
    @Column(name = "title")
    private String title;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "categoryId")
    private Collection<ProductTbl> productTblCollection;

    public CategoryTbl() {
    }

    public CategoryTbl(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @JsonbTransient
    public Collection<ProductTbl> getProductTblCollection() {
        return productTblCollection;
    }

    public void setProductTblCollection(Collection<ProductTbl> productTblCollection) {
        this.productTblCollection = productTblCollection;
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
        if (!(object instanceof CategoryTbl)) {
            return false;
        }
        CategoryTbl other = (CategoryTbl) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.CategoryTbl[ id=" + id + " ]";
    }
    
}
