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
@XmlType(name = "VersionAttributeType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "column" })
public class JaxbHbmVersionAttributeType extends JaxbHbmBaseVersionAttributeType implements Serializable, SingularAttributeInfo, ToolingHintContainer
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmColumnType> column;
    @XmlAttribute(name = "insert")
    protected Boolean insert;
    @XmlAttribute(name = "type")
    protected String type;
    @XmlAttribute(name = "unsaved-value")
    protected JaxbHbmUnsavedValueVersionEnum unsavedValue;
    
    public List<JaxbHbmColumnType> getColumn() {
        if (this.column == null) {
            this.column = new ArrayList<JaxbHbmColumnType>();
        }
        return this.column;
    }
    
    public Boolean isInsert() {
        return this.insert;
    }
    
    public void setInsert(final Boolean value) {
        this.insert = value;
    }
    
    public String getType() {
        if (this.type == null) {
            return "integer";
        }
        return this.type;
    }
    
    public void setType(final String value) {
        this.type = value;
    }
    
    public JaxbHbmUnsavedValueVersionEnum getUnsavedValue() {
        if (this.unsavedValue == null) {
            return JaxbHbmUnsavedValueVersionEnum.UNDEFINED;
        }
        return this.unsavedValue;
    }
    
    public void setUnsavedValue(final JaxbHbmUnsavedValueVersionEnum value) {
        this.unsavedValue = value;
    }
}
