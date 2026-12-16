// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.TemporalTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter14 extends XmlAdapter<String, TemporalType>
{
    @Override
    public TemporalType unmarshal(final String value) {
        return TemporalTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final TemporalType value) {
        return TemporalTypeMarshalling.toXml(value);
    }
}
