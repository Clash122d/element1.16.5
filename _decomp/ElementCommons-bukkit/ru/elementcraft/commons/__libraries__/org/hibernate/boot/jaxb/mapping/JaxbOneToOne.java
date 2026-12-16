// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "one-to-one", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "primaryKeyJoinColumn", "primaryKeyForeignKey", "joinColumn", "foreignKey", "joinTable", "cascade" })
public class JaxbOneToOne implements Serializable, ToOneAttribute
{
    @XmlElement(name = "primary-key-join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbPrimaryKeyJoinColumn> primaryKeyJoinColumn;
    @XmlElement(name = "primary-key-foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey primaryKeyForeignKey;
    @XmlElement(name = "join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJoinColumn> joinColumn;
    @XmlElement(name = "foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey foreignKey;
    @XmlElement(name = "join-table", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbJoinTable joinTable;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCascadeType cascade;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "target-entity")
    protected String targetEntity;
    @XmlAttribute(name = "fetch")
    @XmlJavaTypeAdapter(Adapter9.class)
    protected FetchType fetch;
    @XmlAttribute(name = "fetch-mode")
    protected JaxbSingularFetchMode fetchMode;
    @XmlAttribute(name = "optional")
    protected Boolean optional;
    @XmlAttribute(name = "access")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected AccessType access;
    @XmlAttribute(name = "attribute-accessor")
    protected String attributeAccessor;
    @XmlAttribute(name = "mapped-by")
    protected String mappedBy;
    @XmlAttribute(name = "orphan-removal")
    protected Boolean orphanRemoval;
    @XmlAttribute(name = "maps-id")
    protected String mapsId;
    @XmlAttribute(name = "id")
    protected Boolean id;
    
    public List<JaxbPrimaryKeyJoinColumn> getPrimaryKeyJoinColumn() {
        if (this.primaryKeyJoinColumn == null) {
            this.primaryKeyJoinColumn = new ArrayList<JaxbPrimaryKeyJoinColumn>();
        }
        return this.primaryKeyJoinColumn;
    }
    
    public JaxbForeignKey getPrimaryKeyForeignKey() {
        return this.primaryKeyForeignKey;
    }
    
    public void setPrimaryKeyForeignKey(final JaxbForeignKey value) {
        this.primaryKeyForeignKey = value;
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
    
    @Override
    public JaxbJoinTable getJoinTable() {
        return this.joinTable;
    }
    
    @Override
    public void setJoinTable(final JaxbJoinTable value) {
        this.joinTable = value;
    }
    
    @Override
    public JaxbCascadeType getCascade() {
        return this.cascade;
    }
    
    @Override
    public void setCascade(final JaxbCascadeType value) {
        this.cascade = value;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void setName(final String value) {
        this.name = value;
    }
    
    @Override
    public String getTargetEntity() {
        return this.targetEntity;
    }
    
    @Override
    public void setTargetEntity(final String value) {
        this.targetEntity = value;
    }
    
    @Override
    public FetchType getFetch() {
        return this.fetch;
    }
    
    @Override
    public void setFetch(final FetchType value) {
        this.fetch = value;
    }
    
    @Override
    public JaxbSingularFetchMode getFetchMode() {
        return this.fetchMode;
    }
    
    @Override
    public void setFetchMode(final JaxbSingularFetchMode value) {
        this.fetchMode = value;
    }
    
    public Boolean isOptional() {
        return this.optional;
    }
    
    public void setOptional(final Boolean value) {
        this.optional = value;
    }
    
    @Override
    public AccessType getAccess() {
        return this.access;
    }
    
    @Override
    public void setAccess(final AccessType value) {
        this.access = value;
    }
    
    @Override
    public String getAttributeAccessor() {
        return this.attributeAccessor;
    }
    
    @Override
    public void setAttributeAccessor(final String value) {
        this.attributeAccessor = value;
    }
    
    public String getMappedBy() {
        return this.mappedBy;
    }
    
    public void setMappedBy(final String value) {
        this.mappedBy = value;
    }
    
    public Boolean isOrphanRemoval() {
        return this.orphanRemoval;
    }
    
    public void setOrphanRemoval(final Boolean value) {
        this.orphanRemoval = value;
    }
    
    public String getMapsId() {
        return this.mapsId;
    }
    
    public void setMapsId(final String value) {
        this.mapsId = value;
    }
    
    public Boolean isId() {
        return this.id;
    }
    
    public void setId(final Boolean value) {
        this.id = value;
    }
}
