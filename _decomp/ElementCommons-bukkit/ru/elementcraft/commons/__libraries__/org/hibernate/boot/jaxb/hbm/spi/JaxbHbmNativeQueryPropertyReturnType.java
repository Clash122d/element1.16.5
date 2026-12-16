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
@XmlType(name = "NativeQueryPropertyReturnType", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "returnColumn" })
public class JaxbHbmNativeQueryPropertyReturnType implements Serializable
{
    @XmlElement(name = "return-column", namespace = "http://www.hibernate.org/xsd/orm/hbm")
    protected List<JaxbHbmReturnColumn> returnColumn;
    @XmlAttribute(name = "column")
    protected String column;
    @XmlAttribute(name = "name", required = true)
    protected String name;
    
    public List<JaxbHbmReturnColumn> getReturnColumn() {
        if (this.returnColumn == null) {
            this.returnColumn = new ArrayList<JaxbHbmReturnColumn>();
        }
        return this.returnColumn;
    }
    
    public String getColumn() {
        return this.column;
    }
    
    public void setColumn(final String value) {
        this.column = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String value) {
        this.name = value;
    }
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class JaxbHbmReturnColumn implements Serializable
    {
        @XmlAttribute(name = "name", required = true)
        protected String name;
        
        public String getName() {
            return this.name;
        }
        
        public void setName(final String value) {
            this.name = value;
        }
    }
}
