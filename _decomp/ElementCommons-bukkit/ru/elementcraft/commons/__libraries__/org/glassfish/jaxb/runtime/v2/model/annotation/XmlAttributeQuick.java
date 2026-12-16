// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAttribute;

final class XmlAttributeQuick extends Quick implements XmlAttribute
{
    private final XmlAttribute core;
    
    public XmlAttributeQuick(final Locatable upstream, final XmlAttribute core) {
        super(upstream);
        this.core = core;
    }
    
    @Override
    protected Annotation getAnnotation() {
        return this.core;
    }
    
    @Override
    protected Quick newInstance(final Locatable upstream, final Annotation core) {
        return new XmlAttributeQuick(upstream, (XmlAttribute)core);
    }
    
    @Override
    public Class<XmlAttribute> annotationType() {
        return XmlAttribute.class;
    }
    
    @Override
    public String name() {
        return this.core.name();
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
