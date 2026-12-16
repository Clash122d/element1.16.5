// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.EnumTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter8 extends XmlAdapter<String, EnumType>
{
    @Override
    public EnumType unmarshal(final String value) {
        return EnumTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final EnumType value) {
        return EnumTypeMarshalling.toXml(value);
    }
}
