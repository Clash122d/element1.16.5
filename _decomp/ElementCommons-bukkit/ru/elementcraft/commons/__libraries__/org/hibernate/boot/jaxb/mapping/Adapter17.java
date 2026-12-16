// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.ResultCheckStyleMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter17 extends XmlAdapter<String, ExecuteUpdateResultCheckStyle>
{
    @Override
    public ExecuteUpdateResultCheckStyle unmarshal(final String value) {
        return ResultCheckStyleMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final ExecuteUpdateResultCheckStyle value) {
        return ResultCheckStyleMarshalling.toXml(value);
    }
}
