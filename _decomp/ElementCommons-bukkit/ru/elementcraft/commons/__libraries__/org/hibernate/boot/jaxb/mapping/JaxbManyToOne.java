// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchemaType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "many-to-one", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "joinColumn", "foreignKey", "joinTable", "cascade", "onDelete" })
public class JaxbManyToOne implements Serializable, ToOneAttribute
{
    @XmlElement(name = "join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJoinColumn> joinColumn;
    @XmlElement(name = "foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey foreignKey;
    @XmlElement(name = "join-table", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbJoinTable joinTable;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCascadeType cascade;
    @XmlElement(name = "on-delete", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter18.class)
    @XmlSchemaType(name = "token")
    protected OnDeleteAction onDelete;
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
    @XmlAttribute(name = "maps-id")
    protected String mapsId;
    @XmlAttribute(name = "id")
    protected Boolean id;
    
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
    
    public OnDeleteAction getOnDelete() {
        return this.onDelete;
    }
    
    public void setOnDelete(final OnDeleteAction value) {
        this.onDelete = value;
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
