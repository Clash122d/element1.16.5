// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.GenerationTypeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter10 extends XmlAdapter<String, GenerationType>
{
    @Override
    public GenerationType unmarshal(final String value) {
        return GenerationTypeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final GenerationType value) {
        return GenerationTypeMarshalling.toXml(value);
    }
}
