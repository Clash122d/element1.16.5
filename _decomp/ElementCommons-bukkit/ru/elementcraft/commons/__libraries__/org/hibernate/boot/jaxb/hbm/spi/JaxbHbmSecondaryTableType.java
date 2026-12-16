// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElements;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SecondaryTableType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "subselect", "comment", "key", "attributes", "sqlInsert", "sqlUpdate", "sqlDelete" })
public class JaxbHbmSecondaryTableType implements Serializable, TableInformationContainer
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String subselect;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected String comment;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm", required = true)
    protected JaxbHbmKeyType key;
    @XmlElements({ @XmlElement(name = "property", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmBasicAttributeType.class), @XmlElement(name = "many-to-one", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmManyToOneType.class), @XmlElement(name = "component", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmCompositeAttributeType.class), @XmlElement(name = "dynamic-component", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmDynamicComponentType.class), @XmlElement(name = "any", namespace = "http://www.hibernate.org/xsd/orm/hbm", type = JaxbHbmAnyAssociationType.class) })
    protected List<Serializable> attributes;
    @XmlElement(name = "sql-insert", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCustomSqlDmlType sqlInsert;
    @XmlElement(name = "sql-update", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCustomSqlDmlType sqlUpdate;
    @XmlElement(name = "sql-delete", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmCustomSqlDmlType sqlDelete;
    @XmlAttribute(name = "fetch")
    protected JaxbHbmFetchStyleEnum fetch;
    @XmlAttribute(name = "inverse")
    protected Boolean inverse;
    @XmlAttribute(name = "optional")
    protected Boolean optional;
    @XmlAttribute(name = "schema")
    protected String schema;
    @XmlAttribute(name = "catalog")
    protected String catalog;
    @XmlAttribute(name = "table")
    protected String table;
    @XmlAttribute(name = "subselect")
    protected String subselectAttribute;
    
    @Override
    public String getSubselect() {
        return this.subselect;
    }
    
    public void setSubselect(final String value) {
        this.subselect = value;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String value) {
        this.comment = value;
    }
    
    public JaxbHbmKeyType getKey() {
        return this.key;
    }
    
    public void setKey(final JaxbHbmKeyType value) {
        this.key = value;
    }
    
    public List<Serializable> getAttributes() {
        if (this.attributes == null) {
            this.attributes = new ArrayList<Serializable>();
        }
        return this.attributes;
    }
    
    public JaxbHbmCustomSqlDmlType getSqlInsert() {
        return this.sqlInsert;
    }
    
    public void setSqlInsert(final JaxbHbmCustomSqlDmlType value) {
        this.sqlInsert = value;
    }
    
    public JaxbHbmCustomSqlDmlType getSqlUpdate() {
        return this.sqlUpdate;
    }
    
    public void setSqlUpdate(final JaxbHbmCustomSqlDmlType value) {
        this.sqlUpdate = value;
    }
    
    public JaxbHbmCustomSqlDmlType getSqlDelete() {
        return this.sqlDelete;
    }
    
    public void setSqlDelete(final JaxbHbmCustomSqlDmlType value) {
        this.sqlDelete = value;
    }
    
    public JaxbHbmFetchStyleEnum getFetch() {
        if (this.fetch == null) {
            return JaxbHbmFetchStyleEnum.JOIN;
        }
        return this.fetch;
    }
    
    public void setFetch(final JaxbHbmFetchStyleEnum value) {
        this.fetch = value;
    }
    
    public boolean isInverse() {
        return this.inverse != null && this.inverse;
    }
    
    public void setInverse(final Boolean value) {
        this.inverse = value;
    }
    
    public boolean isOptional() {
        return this.optional != null && this.optional;
    }
    
    public void setOptional(final Boolean value) {
        this.optional = value;
    }
    
    @Override
    public String getSchema() {
        return this.schema;
    }
    
    public void setSchema(final String value) {
        this.schema = value;
    }
    
    @Override
    public String getCatalog() {
        return this.catalog;
    }
    
    public void setCatalog(final String value) {
        this.catalog = value;
    }
    
    @Override
    public String getTable() {
        return this.table;
    }
    
    public void setTable(final String value) {
        this.table = value;
    }
    
    @Override
    public String getSubselectAttribute() {
        return this.subselectAttribute;
    }
    
    public void setSubselectAttribute(final String value) {
        this.subselectAttribute = value;
    }
}
