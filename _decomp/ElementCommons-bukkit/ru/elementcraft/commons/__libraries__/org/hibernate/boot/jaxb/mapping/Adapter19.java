// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.FlushModeMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter19 extends XmlAdapter<String, FlushMode>
{
    @Override
    public FlushMode unmarshal(final String value) {
        return FlushModeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final FlushMode value) {
        return FlushModeMarshalling.toXml(value);
    }
}
