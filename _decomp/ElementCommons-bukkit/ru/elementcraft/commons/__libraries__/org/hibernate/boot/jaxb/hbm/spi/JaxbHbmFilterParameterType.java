// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FilterParameterType", namespace = "http://www.hibernate.org/xsd/orm/hbm")
public class JaxbHbmFilterParameterType implements Serializable
{
    @XmlAttribute(name = "name", required = true)
    protected String parameterName;
    @XmlAttribute(name = "type", required = true)
    protected String parameterValueTypeName;
    
    public String getParameterName() {
        return this.parameterName;
    }
    
    public void setParameterName(final String value) {
        this.parameterName = value;
    }
    
    public String getParameterValueTypeName() {
        return this.parameterValueTypeName;
    }
    
    public void setParameterValueTypeName(final String value) {
        this.parameterValueTypeName = value;
    }
}
