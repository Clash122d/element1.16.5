// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.ParameterModeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter13 extends XmlAdapter<String, ParameterMode>
{
    @Override
    public ParameterMode unmarshal(final String value) {
        return ParameterModeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final ParameterMode value) {
        return ParameterModeMarshalling.toXml(value);
    }
}
