// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.OnDeleteActionMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter18 extends XmlAdapter<String, OnDeleteAction>
{
    @Override
    public OnDeleteAction unmarshal(final String value) {
        return OnDeleteActionMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final OnDeleteAction value) {
        return OnDeleteActionMarshalling.toXml(value);
    }
}
