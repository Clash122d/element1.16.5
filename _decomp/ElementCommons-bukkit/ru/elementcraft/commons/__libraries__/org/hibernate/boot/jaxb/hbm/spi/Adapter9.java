// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.OptimisticLockStyleConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter9 extends XmlAdapter<String, OptimisticLockStyle>
{
    @Override
    public OptimisticLockStyle unmarshal(final String value) {
        return OptimisticLockStyleConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final OptimisticLockStyle value) {
        return OptimisticLockStyleConverter.toXml(value);
    }
}
