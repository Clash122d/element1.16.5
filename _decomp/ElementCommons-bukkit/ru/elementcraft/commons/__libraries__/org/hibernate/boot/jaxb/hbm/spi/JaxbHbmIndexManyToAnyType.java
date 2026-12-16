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
@XmlType(name = "index-many-to-any-type", namespace = "http://www.hibernate.org/xsd/orm/hbm", propOrder = { "column" })
public class JaxbHbmIndexManyToAnyType implements Serializable
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/hbm", required = true)
    protected List<JaxbHbmColumnType> column;
    @XmlAttribute(name = "id-type", required = true)
    protected String idType;
    @XmlAttribute(name = "meta-type")
    protected String metaType;
    
    public List<JaxbHbmColumnType> getColumn() {
        if (this.column == null) {
            this.column = new ArrayList<JaxbHbmColumnType>();
        }
        return this.column;
    }
    
    public String getIdType() {
        return this.idType;
    }
    
    public void setIdType(final String value) {
        this.idType = value;
    }
    
    public String getMetaType() {
        return this.metaType;
    }
    
    public void setMetaType(final String value) {
        this.metaType = value;
    }
}
