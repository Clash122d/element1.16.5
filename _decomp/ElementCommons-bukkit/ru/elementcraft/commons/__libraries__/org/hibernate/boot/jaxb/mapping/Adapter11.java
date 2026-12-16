// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.InheritanceTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter11 extends XmlAdapter<String, InheritanceType>
{
    @Override
    public InheritanceType unmarshal(final String value) {
        return InheritanceTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final InheritanceType value) {
        return InheritanceTypeMarshalling.toXml(value);
    }
}
