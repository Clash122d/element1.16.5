// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.CacheModeMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter16 extends XmlAdapter<String, CacheMode>
{
    @Override
    public CacheMode unmarshal(final String value) {
        return CacheModeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final CacheMode value) {
        return CacheModeMarshalling.toXml(value);
    }
}
