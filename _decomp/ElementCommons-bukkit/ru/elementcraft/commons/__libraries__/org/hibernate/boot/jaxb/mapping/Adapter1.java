// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.AccessTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter1 extends XmlAdapter<String, AccessType>
{
    @Override
    public AccessType unmarshal(final String value) {
        return AccessTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final AccessType value) {
        return AccessTypeMarshalling.toXml(value);
    }
}
