// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.LockModeTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter12 extends XmlAdapter<String, LockModeType>
{
    @Override
    public LockModeType unmarshal(final String value) {
        return LockModeTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final LockModeType value) {
        return LockModeTypeMarshalling.toXml(value);
    }
}
