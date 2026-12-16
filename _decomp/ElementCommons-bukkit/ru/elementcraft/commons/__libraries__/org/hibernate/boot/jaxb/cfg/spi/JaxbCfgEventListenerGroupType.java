// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EventListenerGroupType", namespace = "http://www.hibernate.org/xsd/orm/cfg", propOrder = { "listener" })
public class JaxbCfgEventListenerGroupType
{
    @XmlElement(namespace = "http://www.hibernate.org/xsd/orm/cfg")
    protected List<JaxbCfgEventListenerType> listener;
    @XmlAttribute(name = "type", required = true)
    protected JaxbCfgEventTypeEnum type;
    
    public List<JaxbCfgEventListenerType> getListener() {
        if (this.listener == null) {
            this.listener = new ArrayList<JaxbCfgEventListenerType>();
        }
        return this.listener;
    }
    
    public JaxbCfgEventTypeEnum getType() {
        return this.type;
    }
    
    public void setType(final JaxbCfgEventTypeEnum value) {
        this.type = value;
    }
}
