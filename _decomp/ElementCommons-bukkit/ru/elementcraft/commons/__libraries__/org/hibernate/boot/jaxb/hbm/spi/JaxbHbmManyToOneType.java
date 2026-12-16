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
@XmlType(name = "ManyToOneType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "columnOrFormula" })
public class JaxbHbmManyToOneType extends JaxbHbmToolingHintContainer implements Serializable, SingularAttributeInfo, ToolingHintContainer
{
    @XmlElements({ @XmlElement(name = "column", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmColumnType.class), @XmlElement(name = "formula", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = String.class) })
    protected List<Serializable> columnOrFormula;
    @XmlAttribute(name = "access")
    protected String access;
    @XmlAttribute(name = "cascade")
    protected String cascade;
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
    @XmlAttribute(name = "index")
    protected String index;
    @XmlAttribute(name = "insert")
    protected Boolean insert;
    @XmlAttribute(name = "lazy")
    protected JaxbHbmLazyWithNoProxyEnum lazy;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "not-found")
    protected JaxbHbmNotFoundEnum notFound;
    @XmlAttribute(name = "not-null")
    protected Boolean notNull;
    @XmlAttribute(name = "optimistic-lock")
    protected Boolean optimisticLock;
    @XmlAttribute(name = "outer-join")
    protected JaxbHbmOuterJoinEnum outerJoin;
    @XmlAttribute(name = "property-ref")
    protected String propertyRef;
    @XmlAttribute(name = "unique")
    protected Boolean unique;
    @XmlAttribute(name = "unique-key")
    protected String uniqueKey;
    @XmlAttribute(name = "update")
    protected Boolean update;
    @XmlAttribute(name = "on-delete")
    protected JaxbHbmOnDeleteEnum onDelete;
    
    public List<Serializable> getColumnOrFormula() {
        if (this.columnOrFormula == null) {
            this.columnOrFormula = new ArrayList<Serializable>();
        }
        return this.columnOrFormula;
    }
    
    @Override
    public String getAccess() {
        return this.access;
    }
    
    public void setAccess(final String value) {
        this.access = value;
    }
    
    public String getCascade() {
        return this.cascade;
    }
    
    public void setCascade(final String value) {
        this.cascade = value;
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
    
    public String getIndex() {
        return this.index;
    }
    
    public void setIndex(final String value) {
        this.index = value;
    }
    
    public boolean isInsert() {
        return this.insert == null || this.insert;
    }
    
    public void setInsert(final Boolean value) {
        this.insert = value;
    }
    
    public JaxbHbmLazyWithNoProxyEnum getLazy() {
        return this.lazy;
    }
    
    public void setLazy(final JaxbHbmLazyWithNoProxyEnum value) {
        this.lazy = value;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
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
    
    public Boolean isNotNull() {
        return this.notNull;
    }
    
    public void setNotNull(final Boolean value) {
        this.notNull = value;
    }
    
    public boolean isOptimisticLock() {
        return this.optimisticLock == null || this.optimisticLock;
    }
    
    public void setOptimisticLock(final Boolean value) {
        this.optimisticLock = value;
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
    
    public String getUniqueKey() {
        return this.uniqueKey;
    }
    
    public void setUniqueKey(final String value) {
        this.uniqueKey = value;
    }
    
    public boolean isUpdate() {
        return this.update == null || this.update;
    }
    
    public void setUpdate(final Boolean value) {
        this.update = value;
    }
    
    public JaxbHbmOnDeleteEnum getOnDelete() {
        if (this.onDelete == null) {
            return JaxbHbmOnDeleteEnum.NOACTION;
        }
        return this.onDelete;
    }
    
    public void setOnDelete(final JaxbHbmOnDeleteEnum value) {
        this.onDelete = value;
    }
}
