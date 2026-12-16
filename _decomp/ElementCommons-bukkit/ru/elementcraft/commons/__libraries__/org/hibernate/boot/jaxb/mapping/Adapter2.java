// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall.CollectionClassificationMarshalling;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class Adapter2 extends XmlAdapter<String, CollectionClassification>
{
    @Override
    public CollectionClassification unmarshal(final String value) {
        return CollectionClassificationMarshalling.fromXml(value);
    }
    
    @Override
    public String marshal(final CollectionClassification value) {
        return CollectionClassificationMarshalling.toXml(value);
    }
}
