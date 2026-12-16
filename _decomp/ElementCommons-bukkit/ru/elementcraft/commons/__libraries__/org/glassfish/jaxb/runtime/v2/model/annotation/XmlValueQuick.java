// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlValue;

final class XmlValueQuick extends Quick implements XmlValue
{
    private final XmlValue core;
    
    public XmlValueQuick(final Locatable upstream, final XmlValue core) {
        super(upstream);
        this.core = core;
    }
    
    @Override
    protected Annotation getAnnotation() {
        return this.core;
    }
    
    @Override
    protected Quick newInstance(final Locatable upstream, final Annotation core) {
        return new XmlValueQuick(upstream, (XmlValue)core);
    }
    
    @Override
    public Class<XmlValue> annotationType() {
        return XmlValue.class;
    }
}
