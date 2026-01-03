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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Henil
 */
@Entity
@Table(name = "book_table")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "BookTable.findAll", query = "SELECT b FROM BookTable b"),
    @NamedQuery(name = "BookTable.findById", query = "SELECT b FROM BookTable b WHERE b.id = :id"),
    @NamedQuery(name = "BookTable.findByTitle", query = "SELECT b FROM BookTable b WHERE b.title = :title"),
    @NamedQuery(name = "BookTable.findByPublishDate", query = "SELECT b FROM BookTable b WHERE b.publishDate = :publishDate")})
public class BookTable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 45)
    @Column(name = "title")
    private String title;
    @Column(name = "publish_date")
    @Temporal(TemporalType.DATE)
    private Date publishDate;
    @JoinColumn(name = "auther_id", referencedColumnName = "id")
    @ManyToOne
    private AutherTable autherId;

    public BookTable() {
    }

    public BookTable(Integer id) {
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

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    public AutherTable getAutherId() {
        return autherId;
    }

    public void setAutherId(AutherTable autherId) {
        this.autherId = autherId;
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
        if (!(object instanceof BookTable)) {
            return false;
        }
        BookTable other = (BookTable) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.BookTable[ id=" + id + " ]";
    }
    
}
