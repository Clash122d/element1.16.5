// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal.ExecuteUpdateResultCheckStyleConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter3 extends XmlAdapter<String, ExecuteUpdateResultCheckStyle>
{
    @Override
    public ExecuteUpdateResultCheckStyle unmarshal(final String value) {
        return ExecuteUpdateResultCheckStyleConverter.fromXml(value);
    }
    
    @Override
    public String marshal(final ExecuteUpdateResultCheckStyle value) {
        return ExecuteUpdateResultCheckStyleConverter.toXml(value);
    }
}
