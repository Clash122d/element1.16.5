// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.CacheAccessTypeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter2 extends XmlAdapter<String, AccessType>
{
    @Override
    public AccessType unmarshal(final String value) {
        return CacheAccessTypeConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final AccessType value) {
        return CacheAccessTypeConverter.toXml(value);
    }
}
