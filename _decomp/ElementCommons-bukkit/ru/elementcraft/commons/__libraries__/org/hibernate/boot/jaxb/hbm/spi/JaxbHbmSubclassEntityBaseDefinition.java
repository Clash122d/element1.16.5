// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSeeAlso;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAccessorType;
import java.io.Serializable;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SubclassEntityBaseDefinition", namespace = "http://www.hibernate.org/xsd/orm/hbm")
@XmlSeeAlso({ JaxbHbmDiscriminatorSubclassEntityType.class, JaxbHbmJoinedSubclassEntityType.class, JaxbHbmUnionSubclassEntityType.class })
public abstract class JaxbHbmSubclassEntityBaseDefinition extends JaxbHbmEntityBaseDefinition implements Serializable
{
    @XmlAttribute(name = "extends")
    protected String _extends;
    
    public String getExtends() {
        return this._extends;
    }
    
    public void setExtends(final String value) {
        this._extends = value;
    }
}
