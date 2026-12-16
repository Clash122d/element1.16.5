// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlEnum;

final class XmlEnumQuick extends Quick implements XmlEnum
{
    private final XmlEnum core;
    
    public XmlEnumQuick(final Locatable upstream, final XmlEnum core) {
        super(upstream);
        this.core = core;
    }
    
    @Override
    protected Annotation getAnnotation() {
        return this.core;
    }
    
    @Override
    protected Quick newInstance(final Locatable upstream, final Annotation core) {
        return new XmlEnumQuick(upstream, (XmlEnum)core);
    }
    
    @Override
    public Class<XmlEnum> annotationType() {
        return XmlEnum.class;
    }
    
    @Override
    public Class value() {
        return this.core.value();
    }
}
