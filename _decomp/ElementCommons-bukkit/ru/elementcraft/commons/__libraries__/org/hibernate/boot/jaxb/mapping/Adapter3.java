// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.PolymorphismTypeMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.PolymorphismType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter3 extends XmlAdapter<String, PolymorphismType>
{
    @Override
    public PolymorphismType unmarshal(final String value) {
        return PolymorphismTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final PolymorphismType value) {
        return PolymorphismTypeMarshalling.toXml(value);
    }
}
