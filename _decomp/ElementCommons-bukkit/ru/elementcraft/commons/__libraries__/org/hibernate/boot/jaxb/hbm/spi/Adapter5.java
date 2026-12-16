// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.FlushModeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter5 extends XmlAdapter<String, FlushMode>
{
    @Override
    public FlushMode unmarshal(final String value) {
        return FlushModeConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final FlushMode value) {
        return FlushModeConverter.toXml(value);
    }
}
