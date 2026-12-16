// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchemaType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "one-to-many", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "orderBy", "orderColumn", "sort", "mapKey", "mapKeyClass", "mapKeyTemporal", "mapKeyEnumerated", "mapKeyAttributeOverride", "mapKeyConvert", "mapKeyColumn", "mapKeyJoinColumn", "mapKeyForeignKey", "joinTable", "joinColumn", "foreignKey", "cascade", "onDelete" })
public class JaxbOneToMany implements Serializable, AssociationAttribute, CollectionAttribute
{
    @XmlElement(name = "order-by", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String orderBy;
    @XmlElement(name = "order-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbOrderColumn orderColumn;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String sort;
    @XmlElement(name = "map-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbMapKey mapKey;
    @XmlElement(name = "map-key-class", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbMapKeyClass mapKeyClass;
    @XmlElement(name = "map-key-temporal", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter14.class)
    @XmlSchemaType(name = "token")
    protected TemporalType mapKeyTemporal;
    @XmlElement(name = "map-key-enumerated", namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter8.class)
    @XmlSchemaType(name = "token")
    protected EnumType mapKeyEnumerated;
    @XmlElement(name = "map-key-attribute-override", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbAttributeOverride> mapKeyAttributeOverride;
    @XmlElement(name = "map-key-convert", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbConvert> mapKeyConvert;
    @XmlElement(name = "map-key-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbMapKeyColumn mapKeyColumn;
    @XmlElement(name = "map-key-join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbMapKeyJoinColumn> mapKeyJoinColumn;
    @XmlElement(name = "map-key-foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey mapKeyForeignKey;
    @XmlElement(name = "join-table", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbJoinTable joinTable;
    @XmlElement(name = "join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbJoinColumn> joinColumn;
    @XmlElement(name = "foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey foreignKey;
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
    protected JaxbPluralFetchMode fetchMode;
    @XmlAttribute(name = "access")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected AccessType access;
    @XmlAttribute(name = "attribute-accessor")
    protected String attributeAccessor;
    @XmlAttribute(name = "mapped-by")
    protected String mappedBy;
    @XmlAttribute(name = "orphan-removal")
    protected Boolean orphanRemoval;
    
    @Override
    public String getOrderBy() {
        return this.orderBy;
    }
    
    @Override
    public void setOrderBy(final String value) {
        this.orderBy = value;
    }
    
    @Override
    public JaxbOrderColumn getOrderColumn() {
        return this.orderColumn;
    }
    
    @Override
    public void setOrderColumn(final JaxbOrderColumn value) {
        this.orderColumn = value;
    }
    
    @Override
    public String getSort() {
        return this.sort;
    }
    
    @Override
    public void setSort(final String value) {
        this.sort = value;
    }
    
    @Override
    public JaxbMapKey getMapKey() {
        return this.mapKey;
    }
    
    @Override
    public void setMapKey(final JaxbMapKey value) {
        this.mapKey = value;
    }
    
    @Override
    public JaxbMapKeyClass getMapKeyClass() {
        return this.mapKeyClass;
    }
    
    @Override
    public void setMapKeyClass(final JaxbMapKeyClass value) {
        this.mapKeyClass = value;
    }
    
    @Override
    public TemporalType getMapKeyTemporal() {
        return this.mapKeyTemporal;
    }
    
    @Override
    public void setMapKeyTemporal(final TemporalType value) {
        this.mapKeyTemporal = value;
    }
    
    @Override
    public EnumType getMapKeyEnumerated() {
        return this.mapKeyEnumerated;
    }
    
    @Override
    public void setMapKeyEnumerated(final EnumType value) {
        this.mapKeyEnumerated = value;
    }
    
    @Override
    public List<JaxbAttributeOverride> getMapKeyAttributeOverride() {
        if (this.mapKeyAttributeOverride == null) {
            this.mapKeyAttributeOverride = new ArrayList<JaxbAttributeOverride>();
        }
        return this.mapKeyAttributeOverride;
    }
    
    @Override
    public List<JaxbConvert> getMapKeyConvert() {
        if (this.mapKeyConvert == null) {
            this.mapKeyConvert = new ArrayList<JaxbConvert>();
        }
        return this.mapKeyConvert;
    }
    
    @Override
    public JaxbMapKeyColumn getMapKeyColumn() {
        return this.mapKeyColumn;
    }
    
    @Override
    public void setMapKeyColumn(final JaxbMapKeyColumn value) {
        this.mapKeyColumn = value;
    }
    
    @Override
    public List<JaxbMapKeyJoinColumn> getMapKeyJoinColumn() {
        if (this.mapKeyJoinColumn == null) {
            this.mapKeyJoinColumn = new ArrayList<JaxbMapKeyJoinColumn>();
        }
        return this.mapKeyJoinColumn;
    }
    
    @Override
    public JaxbForeignKey getMapKeyForeignKey() {
        return this.mapKeyForeignKey;
    }
    
    @Override
    public void setMapKeyForeignKey(final JaxbForeignKey value) {
        this.mapKeyForeignKey = value;
    }
    
    @Override
    public JaxbJoinTable getJoinTable() {
        return this.joinTable;
    }
    
    @Override
    public void setJoinTable(final JaxbJoinTable value) {
        this.joinTable = value;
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
    public JaxbPluralFetchMode getFetchMode() {
        return this.fetchMode;
    }
    
    @Override
    public void setFetchMode(final JaxbPluralFetchMode value) {
        this.fetchMode = value;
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
}
