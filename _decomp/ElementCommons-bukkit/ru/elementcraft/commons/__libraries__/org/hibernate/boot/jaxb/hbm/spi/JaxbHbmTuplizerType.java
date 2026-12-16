// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "tuplizer-type", namespace = "http://www.hibernate.org/xsd/orm/hbm")
public class JaxbHbmTuplizerType implements Serializable
{
    @XmlAttribute(name = "class", required = true)
    protected String clazz;
    @XmlAttribute(name = "entity-mode")
    @XmlJavaTypeAdapter(Adapter4.class)
    protected RepresentationMode entityMode;
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public RepresentationMode getEntityMode() {
        return this.entityMode;
    }
    
    public void setEntityMode(final RepresentationMode value) {
        this.entityMode = value;
    }
}
