// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.DiscriminatorTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter7 extends XmlAdapter<String, DiscriminatorType>
{
    @Override
    public DiscriminatorType unmarshal(final String value) {
        return DiscriminatorTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final DiscriminatorType value) {
        return DiscriminatorTypeMarshalling.toXml(value);
    }
}
