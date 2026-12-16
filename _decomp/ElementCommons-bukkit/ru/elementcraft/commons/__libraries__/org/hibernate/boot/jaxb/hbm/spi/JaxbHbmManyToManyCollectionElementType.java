// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElements;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ManyToManyCollectionElementType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "columnOrFormula", "filter" })
public class JaxbHbmManyToManyCollectionElementType extends JaxbHbmToolingHintContainer implements Serializable
{
    @XmlElements({ @XmlElement(name = "column", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmColumnType.class), @XmlElement(name = "formula", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = String.class) })
    protected List<Serializable> columnOrFormula;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmFilterType> filter;
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    @XmlAttribute(name = "embed-xml")
    protected Boolean embedXml;
    @XmlAttribute(name = "entity-name")
    protected String entityName;
    @XmlAttribute(name = "fetch")
    protected JaxbHbmFetchStyleEnum fetch;
    @XmlAttribute(name = "foreign-key")
    protected String foreignKey;
    @XmlAttribute(name = "formula")
    protected String formulaAttribute;
    @XmlAttribute(name = "lazy")
    protected JaxbHbmLazyEnum lazy;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "not-found")
    protected JaxbHbmNotFoundEnum notFound;
    @XmlAttribute(name = "order-by")
    protected String orderBy;
    @XmlAttribute(name = "outer-join")
    protected JaxbHbmOuterJoinEnum outerJoin;
    @XmlAttribute(name = "property-ref")
    protected String propertyRef;
    @XmlAttribute(name = "unique")
    protected Boolean unique;
    @XmlAttribute(name = "where")
    protected String where;
    
    public List<Serializable> getColumnOrFormula() {
        if (this.columnOrFormula == null) {
            this.columnOrFormula = new ArrayList<Serializable>();
        }
        return this.columnOrFormula;
    }
    
    public List<JaxbHbmFilterType> getFilter() {
        if (this.filter == null) {
            this.filter = new ArrayList<JaxbHbmFilterType>();
        }
        return this.filter;
    }
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public String getColumnAttribute() {
        return this.columnAttribute;
    }
    
    public void setColumnAttribute(final String value) {
        this.columnAttribute = value;
    }
    
    public Boolean isEmbedXml() {
        return this.embedXml;
    }
    
    public void setEmbedXml(final Boolean value) {
        this.embedXml = value;
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(final String value) {
        this.entityName = value;
    }
    
    public JaxbHbmFetchStyleEnum getFetch() {
        return this.fetch;
    }
    
    public void setFetch(final JaxbHbmFetchStyleEnum value) {
        this.fetch = value;
    }
    
    public String getForeignKey() {
        return this.foreignKey;
    }
    
    public void setForeignKey(final String value) {
        this.foreignKey = value;
    }
    
    public String getFormulaAttribute() {
        return this.formulaAttribute;
    }
    
    public void setFormulaAttribute(final String value) {
        this.formulaAttribute = value;
    }
    
    public JaxbHbmLazyEnum getLazy() {
        return this.lazy;
    }
    
    public void setLazy(final JaxbHbmLazyEnum value) {
        this.lazy = value;
    }
    
    public String getNode() {
        return this.node;
    }
    
    public void setNode(final String value) {
        this.node = value;
    }
    
    public JaxbHbmNotFoundEnum getNotFound() {
        if (this.notFound == null) {
            return JaxbHbmNotFoundEnum.EXCEPTION;
        }
        return this.notFound;
    }
    
    public void setNotFound(final JaxbHbmNotFoundEnum value) {
        this.notFound = value;
    }
    
    public String getOrderBy() {
        return this.orderBy;
    }
    
    public void setOrderBy(final String value) {
        this.orderBy = value;
    }
    
    public JaxbHbmOuterJoinEnum getOuterJoin() {
        return this.outerJoin;
    }
    
    public void setOuterJoin(final JaxbHbmOuterJoinEnum value) {
        this.outerJoin = value;
    }
    
    public String getPropertyRef() {
        return this.propertyRef;
    }
    
    public void setPropertyRef(final String value) {
        this.propertyRef = value;
    }
    
    public boolean isUnique() {
        return this.unique != null && this.unique;
    }
    
    public void setUnique(final Boolean value) {
        this.unique = value;
    }
    
    public String getWhere() {
        return this.where;
    }
    
    public void setWhere(final String value) {
        this.where = value;
    }
}
