// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.FetchTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter9 extends XmlAdapter<String, FetchType>
{
    @Override
    public FetchType unmarshal(final String value) {
        return FetchTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final FetchType value) {
        return FetchTypeMarshalling.toXml(value);
    }
}
