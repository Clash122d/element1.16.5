// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "convert", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "description" })
public class JaxbConvert implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected String description;
    @XmlAttribute(name = "converter")
    protected String converter;
    @XmlAttribute(name = "attribute-name")
    protected String attributeName;
    @XmlAttribute(name = "disable-conversion")
    protected Boolean disableConversion;
    
    public String getDescription() {
        return this.description;
    }
    
    public void setDescription(final String value) {
        this.description = value;
    }
    
    public String getConverter() {
        return this.converter;
    }
    
    public void setConverter(final String value) {
        this.converter = value;
    }
    
    public String getAttributeName() {
        return this.attributeName;
    }
    
    public void setAttributeName(final String value) {
        this.attributeName = value;
    }
    
    public Boolean isDisableConversion() {
        return this.disableConversion;
    }
    
    public void setDisableConversion(final Boolean value) {
        this.disableConversion = value;
    }
}
