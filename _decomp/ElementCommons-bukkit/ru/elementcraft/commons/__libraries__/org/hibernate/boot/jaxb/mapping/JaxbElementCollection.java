// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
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
@XmlType(name = "element-collection", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "orderBy", "orderColumn", "sort", "mapKey", "mapKeyClass", "mapKeyTemporal", "mapKeyEnumerated", "mapKeyAttributeOverride", "mapKeyConvert", "mapKeyColumn", "mapKeyFormula", "mapKeyJoinColumn", "mapKeyForeignKey", "column", "formula", "temporal", "enumerated", "lob", "nationalized", "attributeOverride", "associationOverride", "convert", "collectionTable" })
public class JaxbElementCollection implements Serializable, CollectionAttribute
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
    @XmlElement(name = "map-key-formula", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String mapKeyFormula;
    @XmlElement(name = "map-key-join-column", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbMapKeyJoinColumn> mapKeyJoinColumn;
    @XmlElement(name = "map-key-foreign-key", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbForeignKey mapKeyForeignKey;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbColumn column;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String formula;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter14.class)
    @XmlSchemaType(name = "token")
    protected TemporalType temporal;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter8.class)
    @XmlSchemaType(name = "token")
    protected EnumType enumerated;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbLob lob;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbNationalized nationalized;
    @XmlElement(name = "attribute-override", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbAttributeOverride> attributeOverride;
    @XmlElement(name = "association-override", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbAssociationOverride> associationOverride;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbConvert> convert;
    @XmlElement(name = "collection-table", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbCollectionTable collectionTable;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "target-class")
    protected String targetClass;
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
    @XmlAttribute(name = "optimistic-lock")
    protected Boolean optimisticLock;
    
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
    
    public String getMapKeyFormula() {
        return this.mapKeyFormula;
    }
    
    public void setMapKeyFormula(final String value) {
        this.mapKeyFormula = value;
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
    
    public JaxbColumn getColumn() {
        return this.column;
    }
    
    public void setColumn(final JaxbColumn value) {
        this.column = value;
    }
    
    public String getFormula() {
        return this.formula;
    }
    
    public void setFormula(final String value) {
        this.formula = value;
    }
    
    public TemporalType getTemporal() {
        return this.temporal;
    }
    
    public void setTemporal(final TemporalType value) {
        this.temporal = value;
    }
    
    public EnumType getEnumerated() {
        return this.enumerated;
    }
    
    public void setEnumerated(final EnumType value) {
        this.enumerated = value;
    }
    
    public JaxbLob getLob() {
        return this.lob;
    }
    
    public void setLob(final JaxbLob value) {
        this.lob = value;
    }
    
    public JaxbNationalized getNationalized() {
        return this.nationalized;
    }
    
    public void setNationalized(final JaxbNationalized value) {
        this.nationalized = value;
    }
    
    public List<JaxbAttributeOverride> getAttributeOverride() {
        if (this.attributeOverride == null) {
            this.attributeOverride = new ArrayList<JaxbAttributeOverride>();
        }
        return this.attributeOverride;
    }
    
    public List<JaxbAssociationOverride> getAssociationOverride() {
        if (this.associationOverride == null) {
            this.associationOverride = new ArrayList<JaxbAssociationOverride>();
        }
        return this.associationOverride;
    }
    
    public List<JaxbConvert> getConvert() {
        if (this.convert == null) {
            this.convert = new ArrayList<JaxbConvert>();
        }
        return this.convert;
    }
    
    public JaxbCollectionTable getCollectionTable() {
        return this.collectionTable;
    }
    
    public void setCollectionTable(final JaxbCollectionTable value) {
        this.collectionTable = value;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void setName(final String value) {
        this.name = value;
    }
    
    public String getTargetClass() {
        return this.targetClass;
    }
    
    public void setTargetClass(final String value) {
        this.targetClass = value;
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
    
    public boolean isOptimisticLock() {
        return this.optimisticLock == null || this.optimisticLock;
    }
    
    public void setOptimisticLock(final Boolean value) {
        this.optimisticLock = value;
    }
}
