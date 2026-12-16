// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.Location;
import java.beans.Introspector;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import java.lang.annotation.Annotation;

class GetterSetterPropertySeed<TypeT, ClassDeclT, FieldT, MethodT> implements PropertySeed<TypeT, ClassDeclT, FieldT, MethodT>
{
    protected final MethodT getter;
    protected final MethodT setter;
    private ClassInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> parent;
    
    GetterSetterPropertySeed(final ClassInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> parent, final MethodT getter, final MethodT setter) {
        this.parent = parent;
        this.getter = getter;
        this.setter = setter;
        if (getter == null && setter == null) {
            throw new IllegalArgumentException();
        }
    }
    
    @Override
    public TypeT getRawType() {
        if (this.getter != null) {
            return this.parent.nav().getReturnType(this.getter);
        }
        return (TypeT)this.parent.nav().getMethodParameters(this.setter)[0];
    }
    
    @Override
    public <A extends Annotation> A readAnnotation(final Class<A> annotation) {
        return this.parent.reader().getMethodAnnotation(annotation, this.getter, this.setter, this);
    }
    
    @Override
    public boolean hasAnnotation(final Class<? extends Annotation> annotationType) {
        return this.parent.reader().hasMethodAnnotation(annotationType, this.getName(), this.getter, this.setter, this);
    }
    
    @Override
    public String getName() {
        if (this.getter != null) {
            return this.getName(this.getter);
        }
        return this.getName(this.setter);
    }
    
    private String getName(final MethodT m) {
        final String seed = this.parent.nav().getMethodName(m);
        final String lseed = seed.toLowerCase();
        if (lseed.startsWith("get") || lseed.startsWith("set")) {
            return camelize(seed.substring(3));
        }
        if (lseed.startsWith("is")) {
            return camelize(seed.substring(2));
        }
        return seed;
    }
    
    private static String camelize(final String s) {
        return Introspector.decapitalize(s);
    }
    
    @Override
    public Locatable getUpstream() {
        return this.parent;
    }
    
    @Override
    public Location getLocation() {
        if (this.getter != null) {
            return this.parent.nav().getMethodLocation(this.getter);
        }
        return this.parent.nav().getMethodLocation(this.setter);
    }
}
