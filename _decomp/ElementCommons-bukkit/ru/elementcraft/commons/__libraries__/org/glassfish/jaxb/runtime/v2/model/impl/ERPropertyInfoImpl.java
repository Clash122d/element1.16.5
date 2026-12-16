// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.IllegalAnnotationException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlElementWrapper;
import javax.xml.namespace.QName;

abstract class ERPropertyInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> extends PropertyInfoImpl<TypeT, ClassDeclT, FieldT, MethodT>
{
    private final QName xmlName;
    private final boolean wrapperNillable;
    private final boolean wrapperRequired;
    
    public ERPropertyInfoImpl(final ClassInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> classInfo, final PropertySeed<TypeT, ClassDeclT, FieldT, MethodT> propertySeed) {
        super(classInfo, propertySeed);
        final XmlElementWrapper e = this.seed.readAnnotation(XmlElementWrapper.class);
        boolean nil = false;
        boolean required = false;
        if (!this.isCollection()) {
            this.xmlName = null;
            if (e != null) {
                classInfo.builder.reportError(new IllegalAnnotationException(Messages.XML_ELEMENT_WRAPPER_ON_NON_COLLECTION.format(this.nav().getClassName(this.parent.getClazz()) + "." + this.seed.getName()), e));
            }
        }
        else if (e != null) {
            this.xmlName = this.calcXmlName(e);
            nil = e.nillable();
            required = e.required();
        }
        else {
            this.xmlName = null;
        }
        this.wrapperNillable = nil;
        this.wrapperRequired = required;
    }
    
    public final QName getXmlName() {
        return this.xmlName;
    }
    
    public final boolean isCollectionNillable() {
        return this.wrapperNillable;
    }
    
    public final boolean isCollectionRequired() {
        return this.wrapperRequired;
    }
}
