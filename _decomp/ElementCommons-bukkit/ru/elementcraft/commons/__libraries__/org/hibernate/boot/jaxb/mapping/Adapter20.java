// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.UuidGeneratorStyleMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.UuidGenerator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter20 extends XmlAdapter<String, UuidGenerator.Style>
{
    @Override
    public UuidGenerator.Style unmarshal(final String value) {
        return UuidGeneratorStyleMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final UuidGenerator.Style value) {
        return UuidGeneratorStyleMarshalling.toXml(value);
    }
}
