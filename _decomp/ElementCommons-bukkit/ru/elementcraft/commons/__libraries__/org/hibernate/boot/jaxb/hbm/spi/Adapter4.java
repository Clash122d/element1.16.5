// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.RepresentationModeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter4 extends XmlAdapter<String, RepresentationMode>
{
    @Override
    public RepresentationMode unmarshal(final String value) {
        return RepresentationModeConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final RepresentationMode value) {
        return RepresentationModeConverter.toXml(value);
    }
}
