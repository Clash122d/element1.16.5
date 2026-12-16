// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.GenerationTimingMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter5 extends XmlAdapter<String, GenerationTiming>
{
    @Override
    public GenerationTiming unmarshal(final String value) {
        return GenerationTimingMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final GenerationTiming value) {
        return GenerationTimingMarshalling.toXml(value);
    }
}
