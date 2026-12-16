// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementRef;

final class XmlElementRefQuick extends Quick implements XmlElementRef
{
    private final XmlElementRef core;
    
    public XmlElementRefQuick(final Locatable upstream, final XmlElementRef core) {
        super(upstream);
        this.core = core;
    }
    
    @Override
    protected Annotation getAnnotation() {
        return this.core;
    }
    
    @Override
    protected Quick newInstance(final Locatable upstream, final Annotation core) {
        return new XmlElementRefQuick(upstream, (XmlElementRef)core);
    }
    
    @Override
    public Class<XmlElementRef> annotationType() {
        return XmlElementRef.class;
    }
    
    @Override
    public String name() {
        return this.core.name();
    }
    
    @Override
    public Class type() {
        return this.core.type();
    }
    
    @Override
    public String namespace() {
        return this.core.namespace();
    }
    
    @Override
    public boolean required() {
        return this.core.required();
    }
}
