// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SimpleIdType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "column", "type", "generator" })
public class JaxbHbmSimpleIdType extends JaxbHbmToolingHintContainer implements Serializable, SingularAttributeInfo, ToolingHintContainer, TypeContainer
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmColumnType> column;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmTypeSpecificationType type;
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected JaxbHbmGeneratorSpecificationType generator;
    @XmlAttribute(name = "access")
    protected String access;
    @XmlAttribute(name = "column")
    protected String columnAttribute;
    @XmlAttribute(name = "length")
    protected Integer length;
    @XmlAttribute(name = "name")
    protected String name;
    @XmlAttribute(name = "node")
    protected String node;
    @XmlAttribute(name = "type")
    protected String typeAttribute;
    @XmlAttribute(name = "unsaved-value")
    protected String unsavedValue;
    
    public List<JaxbHbmColumnType> getColumn() {
        if (this.column == null) {
            this.column = new ArrayList<JaxbHbmColumnType>();
        }
        return this.column;
    }
    
    @Override
    public JaxbHbmTypeSpecificationType getType() {
        return this.type;
    }
    
    public void setType(final JaxbHbmTypeSpecificationType value) {
        this.type = value;
    }
    
    public JaxbHbmGeneratorSpecificationType getGenerator() {
        return this.generator;
    }
    
    public void setGenerator(final JaxbHbmGeneratorSpecificationType value) {
        this.generator = value;
    }
    
    @Override
    public String getAccess() {
        return this.access;
    }
    
    public void setAccess(final String value) {
        this.access = value;
    }
    
    public String getColumnAttribute() {
        return this.columnAttribute;
    }
    
    public void setColumnAttribute(final String value) {
        this.columnAttribute = value;
    }
    
    public Integer getLength() {
        return this.length;
    }
    
    public void setLength(final Integer value) {
        this.length = value;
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
    
    @Override
    public String getTypeAttribute() {
        return this.typeAttribute;
    }
    
    public void setTypeAttribute(final String value) {
        this.typeAttribute = value;
    }
    
    public String getUnsavedValue() {
        return this.unsavedValue;
    }
    
    public void setUnsavedValue(final String value) {
        this.unsavedValue = value;
    }
}
