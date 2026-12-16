// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EventListenerType", namespace = "http://www.hibernate.org/xsd/orm/cfg")
public class JaxbCfgEventListenerType
{
    @XmlAttribute(name = "class", required = true)
    protected String clazz;
    @XmlAttribute(name = "type")
    protected JaxbCfgEventTypeEnum type;
    
    public String getClazz() {
        return this.clazz;
    }
    
    public void setClazz(final String value) {
        this.clazz = value;
    }
    
    public JaxbCfgEventTypeEnum getType() {
        return this.type;
    }
    
    public void setType(final JaxbCfgEventTypeEnum value) {
        this.type = value;
    }
}
