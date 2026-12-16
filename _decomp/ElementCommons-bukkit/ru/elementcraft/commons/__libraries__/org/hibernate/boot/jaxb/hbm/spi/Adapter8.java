// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.LockModeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter8 extends XmlAdapter<String, LockMode>
{
    @Override
    public LockMode unmarshal(final String value) {
        return LockModeConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final LockMode value) {
        return LockModeConverter.toXml(value);
    }
}
