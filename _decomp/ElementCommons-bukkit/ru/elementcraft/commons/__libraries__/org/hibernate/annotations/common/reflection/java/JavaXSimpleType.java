// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Type;

final class JavaXSimpleType extends JavaXType
{
    public JavaXSimpleType(final Type type, final TypeEnvironment context, final JavaReflectionManager factory) {
        super(type, context, factory);
    }
    
    @Override
    public boolean isArray() {
        return false;
    }
    
    @Override
    public boolean isCollection() {
        return false;
    }
    
    @Override
    public XClass getElementClass() {
        return this.toXClass(this.approximate());
    }
    
    @Override
    public XClass getClassOrElementClass() {
        return this.getElementClass();
    }
    
    @Override
    public Class<? extends Collection> getCollectionClass() {
        return null;
    }
    
    @Override
    public XClass getType() {
        return this.toXClass(this.approximate());
    }
    
    @Override
    public XClass getMapKey() {
        return null;
    }
}
