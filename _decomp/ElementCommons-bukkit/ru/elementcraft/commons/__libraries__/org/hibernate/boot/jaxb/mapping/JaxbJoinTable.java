// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "join-table", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "comment", "check", "joinColumn", "foreignKey", "inverseJoinColumn", "inverseForeignKey", "uniqueConstraint", "index" })
public class JaxbJoinTable implements Serializable, SchemaAware
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String comment;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String check;
    @XmlElement(name = "join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJoinColumn> joinColumn;
    @XmlElement(name = "foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey foreignKey;
    @XmlElement(name = "inverse-join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJoinColumn> inverseJoinColumn;
    @XmlElement(name = "inverse-foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey inverseForeignKey;
    @XmlElement(name = "unique-constraint", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbUniqueConstraint> uniqueConstraint;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbIndex> index;
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "catalog")
    protected String catalog;
    @XmlAttribute(name = "schema")
    protected String schema;
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String value) {
        this.comment = value;
    }
    
    public String getCheck() {
        return this.check;
    }
    
    public void setCheck(final String value) {
        this.check = value;
    }
    
    public List<JaxbJoinColumn> getJoinColumn() {
        if (this.joinColumn == null) {
            this.joinColumn = new ArrayList<JaxbJoinColumn>();
        }
        return this.joinColumn;
    }
    
    public JaxbForeignKey getForeignKey() {
        return this.foreignKey;
    }
    
    public void setForeignKey(final JaxbForeignKey value) {
        this.foreignKey = value;
    }
    
    public List<JaxbJoinColumn> getInverseJoinColumn() {
        if (this.inverseJoinColumn == null) {
            this.inverseJoinColumn = new ArrayList<JaxbJoinColumn>();
        }
        return this.inverseJoinColumn;
    }
    
    public JaxbForeignKey getInverseForeignKey() {
        return this.inverseForeignKey;
    }
    
    public void setInverseForeignKey(final JaxbForeignKey value) {
        this.inverseForeignKey = value;
    }
    
    public List<JaxbUniqueConstraint> getUniqueConstraint() {
        if (this.uniqueConstraint == null) {
            this.uniqueConstraint = new ArrayList<JaxbUniqueConstraint>();
        }
        return this.uniqueConstraint;
    }
    
    public List<JaxbIndex> getIndex() {
        if (this.index == null) {
            this.index = new ArrayList<JaxbIndex>();
        }
        return this.index;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    @Override
    public String getCatalog() {
        return this.catalog;
    }
    
    @Override
    public void setCatalog(final String value) {
        this.catalog = value;
    }
    
    @Override
    public String getSchema() {
        return this.schema;
    }
    
    @Override
    public void setSchema(final String value) {
        this.schema = value;
    }
}
