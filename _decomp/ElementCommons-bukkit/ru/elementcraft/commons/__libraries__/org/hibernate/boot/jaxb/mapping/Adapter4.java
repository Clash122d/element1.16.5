// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.OptimisticLockStyleMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter4 extends XmlAdapter<String, OptimisticLockStyle>
{
    @Override
    public OptimisticLockStyle unmarshal(final String value) {
        return OptimisticLockStyleMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final OptimisticLockStyle value) {
        return OptimisticLockStyleMarshalling.toXml(value);
    }
}
