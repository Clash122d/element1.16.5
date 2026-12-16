// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.GenerationTimingConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.GenerationTiming;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter6 extends XmlAdapter<String, GenerationTiming>
{
    @Override
    public GenerationTiming unmarshal(final String value) {
        return GenerationTimingConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final GenerationTiming value) {
        return GenerationTimingConverter.toXml(value);
    }
}
