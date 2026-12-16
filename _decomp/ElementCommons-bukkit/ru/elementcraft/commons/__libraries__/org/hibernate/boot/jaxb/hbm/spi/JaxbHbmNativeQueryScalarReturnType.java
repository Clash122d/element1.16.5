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
@XmlType(name = "NativeQueryScalarReturnType", namespace = "http://www.hibernate.org/xsd/orm/hbm")
public class JaxbHbmNativeQueryScalarReturnType implements Serializable, NativeQueryReturn
{
    @XmlAttribute(name = "column", required = true)
    protected String column;
    @XmlAttribute(name = "type")
    protected String type;
    
    public String getColumn() {
        return this.column;
    }
    
    public void setColumn(final String value) {
        this.column = value;
    }
    
    public String getType() {
        return this.type;
    }
    
    public void setType(final String value) {
        this.type = value;
    }
}
