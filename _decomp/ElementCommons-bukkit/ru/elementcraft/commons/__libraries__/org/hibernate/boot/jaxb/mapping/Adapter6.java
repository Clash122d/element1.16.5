// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.ConstraintModeMarshalling;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstraintMode;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter6 extends XmlAdapter<String, ConstraintMode>
{
    @Override
    public ConstraintMode unmarshal(final String value) {
        return ConstraintModeMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final ConstraintMode value) {
        return ConstraintModeMarshalling.toXml(value);
    }
}
