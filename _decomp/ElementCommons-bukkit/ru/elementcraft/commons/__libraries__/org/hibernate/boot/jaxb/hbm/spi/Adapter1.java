// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.CacheModeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter1 extends XmlAdapter<String, CacheMode>
{
    @Override
    public CacheMode unmarshal(final String value) {
        return CacheModeConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final CacheMode value) {
        return CacheModeConverter.toXml(value);
    }
}
