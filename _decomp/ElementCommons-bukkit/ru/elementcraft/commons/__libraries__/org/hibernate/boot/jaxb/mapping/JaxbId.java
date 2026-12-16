// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchemaType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "id", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "column", "generatedValue", "temporal", "tableGenerator", "sequenceGenerator", "uuidGenerator", "unsavedValue", "type" })
public class JaxbId implements Serializable, PersistentAttribute
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbColumn column;
    @XmlElement(name = "generated-value", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbGeneratedValue generatedValue;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping", type = String.class)
    @XmlJavaTypeAdapter(Adapter14.class)
    @XmlSchemaType(name = "token")
    protected TemporalType temporal;
    @XmlElement(name = "table-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbTableGenerator tableGenerator;
    @XmlElement(name = "sequence-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbSequenceGenerator sequenceGenerator;
    @XmlElement(name = "uuid-generator", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbUuidGenerator uuidGenerator;
    @XmlElement(name = "unsaved-value", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String unsavedValue;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected JaxbColumnType type;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    @XmlAttribute(name = "access")
    @XmlJavaTypeAdapter(Adapter1.class)
    protected AccessType access;
    @XmlAttribute(name = "attribute-accessor")
    protected String attributeAccessor;
    @XmlAttribute(name = "jdbc-type-code")
    protected Integer jdbcTypeCode;
    
    public JaxbColumn getColumn() {
        return this.column;
    }
    
    public void setColumn(final JaxbColumn value) {
        this.column = value;
    }
    
    public JaxbGeneratedValue getGeneratedValue() {
        return this.generatedValue;
    }
    
    public void setGeneratedValue(final JaxbGeneratedValue value) {
        this.generatedValue = value;
    }
    
    public TemporalType getTemporal() {
        return this.temporal;
    }
    
    public void setTemporal(final TemporalType value) {
        this.temporal = value;
    }
    
    public JaxbTableGenerator getTableGenerator() {
        return this.tableGenerator;
    }
    
    public void setTableGenerator(final JaxbTableGenerator value) {
        this.tableGenerator = value;
    }
    
    public JaxbSequenceGenerator getSequenceGenerator() {
        return this.sequenceGenerator;
    }
    
    public void setSequenceGenerator(final JaxbSequenceGenerator value) {
        this.sequenceGenerator = value;
    }
    
    public JaxbUuidGenerator getUuidGenerator() {
        return this.uuidGenerator;
    }
    
    public void setUuidGenerator(final JaxbUuidGenerator value) {
        this.uuidGenerator = value;
    }
    
    public String getUnsavedValue() {
        return this.unsavedValue;
    }
    
    public void setUnsavedValue(final String value) {
        this.unsavedValue = value;
    }
    
    public JaxbColumnType getType() {
        return this.type;
    }
    
    public void setType(final JaxbColumnType value) {
        this.type = value;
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
    
    public Integer getJdbcTypeCode() {
        return this.jdbcTypeCode;
    }
    
    public void setJdbcTypeCode(final Integer value) {
        this.jdbcTypeCode = value;
    }
}
