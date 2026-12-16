// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "converter-registration", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbConverterRegistration implements Serializable
{
    @XmlAttribute(name = "converter", required = true)
    protected String converter;
    @XmlAttribute(name = "class")
    protected String clazz;
    @XmlAttribute(name = "auto-apply")
    protected Boolean autoApply;
    
    public String getConverter() {
        return this.converter;
    }
    
    public void setConverter(final String value) {
        this.converter = value;
    }
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public boolean isAutoApply() {
        return this.autoApply == null || this.autoApply;
    }
    
    public void setAutoApply(final Boolean value) {
        this.autoApply = value;
    }
}
