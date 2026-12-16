// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.CacheAccessTypeMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter15 extends XmlAdapter<String, AccessType>
{
    @Override
    public AccessType unmarshal(final String value) {
        return CacheAccessTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final AccessType value) {
        return CacheAccessTypeMarshalling.toXml(value);
    }
}
