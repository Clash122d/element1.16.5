// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementRef;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementRefs;

final class XmlElementRefsQuick extends Quick implements XmlElementRefs
{
    private final XmlElementRefs core;
    
    public XmlElementRefsQuick(final Locatable upstream, final XmlElementRefs core) {
        super(upstream);
        this.core = core;
    }
    
    @Override
    protected Annotation getAnnotation() {
        return this.core;
    }
    
    @Override
    protected Quick newInstance(final Locatable upstream, final Annotation core) {
        return new XmlElementRefsQuick(upstream, (XmlElementRefs)core);
    }
    
    @Override
    public Class<XmlElementRefs> annotationType() {
        return XmlElementRefs.class;
    }
    
    @Override
    public XmlElementRef[] value() {
        return this.core.value();
    }
}
