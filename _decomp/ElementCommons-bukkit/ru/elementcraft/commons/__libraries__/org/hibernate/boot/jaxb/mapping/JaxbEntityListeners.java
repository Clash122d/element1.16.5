// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "entity-listeners", namespace = "http://www.hibernate.org/xsd/orm/mapping", propOrder = { "entityListener" })
public class JaxbEntityListeners implements Serializable
{
    @XmlElement(name = "entity-listener", namespace = "http://www.hibernate.org/xsd/orm/mapping")
    protected List<JaxbEntityListener> entityListener;
    
    public List<JaxbEntityListener> getEntityListener() {
        if (this.entityListener == null) {
            this.entityListener = new ArrayList<JaxbEntityListener>();
        }
        return this.entityListener;
    }
}
