// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeUtils;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;

abstract class JavaXType
{
    private final TypeEnvironment context;
    private final JavaReflectionManager factory;
    private final Type approximatedType;
    private final Type boundType;
    
    protected JavaXType(final Type unboundType, final TypeEnvironment context, final JavaReflectionManager factory) {
        this.context = context;
        this.factory = factory;
        this.boundType = context.bind(unboundType);
        this.approximatedType = factory.toApproximatingEnvironment(context).bind(unboundType);
    }
    
    public abstract boolean isArray();
    
    public abstract boolean isCollection();
    
    public abstract XClass getElementClass();
    
    public abstract XClass getClassOrElementClass();
    
    public abstract Class<? extends Collection> getCollectionClass();
    
    public abstract XClass getMapKey();
    
    public abstract XClass getType();
    
    public boolean isResolved() {
        return TypeUtils.isResolved(this.boundType);
    }
    
    protected Type approximate() {
        return this.approximatedType;
    }
    
    protected XClass toXClass(final Type type) {
        return this.factory.toXClass(type, this.context);
    }
}
