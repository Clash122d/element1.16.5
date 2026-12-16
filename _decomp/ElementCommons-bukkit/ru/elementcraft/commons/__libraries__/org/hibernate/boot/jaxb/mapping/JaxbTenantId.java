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
@XmlType(name = "tenant-id", namespace = "http://www.hibernate.org/xsd/orm/mapping")
public class JaxbTenantId extends JaxbBasic implements Serializable
{
    @XmlAttribute(name = "bind-as-param")
    protected Boolean bindAsParam;
    
    public boolean isBindAsParam() {
        return this.bindAsParam == null || this.bindAsParam;
    }
    
    public void setBindAsParam(final Boolean value) {
        this.bindAsParam = value;
    }
}
