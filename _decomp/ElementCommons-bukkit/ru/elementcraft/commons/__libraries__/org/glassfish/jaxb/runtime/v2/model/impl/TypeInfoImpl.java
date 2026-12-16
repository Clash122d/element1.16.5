// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlType;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchema;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.api.impl.NameConverter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlRootElement;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.AnnotationReader;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.nav.Navigator;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.TypeInfo;

abstract class TypeInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> implements TypeInfo<TypeT, ClassDeclT>, Locatable
{
    private final Locatable upstream;
    protected final TypeInfoSetImpl<TypeT, ClassDeclT, FieldT, MethodT> owner;
    protected ModelBuilder<TypeT, ClassDeclT, FieldT, MethodT> builder;
    
    protected TypeInfoImpl(final ModelBuilder<TypeT, ClassDeclT, FieldT, MethodT> builder, final Locatable upstream) {
        this.builder = builder;
        this.owner = builder.typeInfoSet;
        this.upstream = upstream;
    }
    
    @Override
    public Locatable getUpstream() {
        return this.upstream;
    }
    
    void link() {
        this.builder = null;
    }
    
    protected final Navigator<TypeT, ClassDeclT, FieldT, MethodT> nav() {
        return this.owner.nav;
    }
    
    protected final AnnotationReader<TypeT, ClassDeclT, FieldT, MethodT> reader() {
        return this.owner.reader;
    }
    
    protected final QName parseElementName(final ClassDeclT clazz) {
        final XmlRootElement e = this.reader().getClassAnnotation(XmlRootElement.class, clazz, this);
        if (e == null) {
            return null;
        }
        String local = e.name();
        if (local.equals("##default")) {
            local = NameConverter.standard.toVariableName(this.nav().getClassShortName(clazz));
        }
        String nsUri = e.namespace();
        if (nsUri.equals("##default")) {
            final XmlSchema xs = this.reader().getPackageAnnotation(XmlSchema.class, clazz, this);
            if (xs != null) {
                nsUri = xs.namespace();
            }
            else {
                nsUri = this.builder.defaultNsUri;
            }
        }
        return new QName(nsUri.intern(), local.intern());
    }
    
    protected final QName parseTypeName(final ClassDeclT clazz) {
        return this.parseTypeName(clazz, this.reader().getClassAnnotation(XmlType.class, clazz, this));
    }
    
    protected final QName parseTypeName(final ClassDeclT clazz, final XmlType t) {
        String nsUri = "##default";
        String local = "##default";
        if (t != null) {
            nsUri = t.namespace();
            local = t.name();
        }
        if (local.length() == 0) {
            return null;
        }
        if (local.equals("##default")) {
            local = NameConverter.standard.toVariableName(this.nav().getClassShortName(clazz));
        }
        if (nsUri.equals("##default")) {
            final XmlSchema xs = this.reader().getPackageAnnotation(XmlSchema.class, clazz, this);
            if (xs != null) {
                nsUri = xs.namespace();
            }
            else {
                nsUri = this.builder.defaultNsUri;
            }
        }
        return new QName(nsUri.intern(), local.intern());
    }
}
