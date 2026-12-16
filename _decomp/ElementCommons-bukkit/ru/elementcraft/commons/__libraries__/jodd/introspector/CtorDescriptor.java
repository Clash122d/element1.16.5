// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import java.lang.reflect.Constructor;

public class CtorDescriptor extends Descriptor
{
    protected final Constructor constructor;
    protected final Class[] parameters;
    
    public CtorDescriptor(final ClassDescriptor classDescriptor, final Constructor constructor) {
        super(classDescriptor, ClassUtil.isPublic(constructor));
        this.constructor = constructor;
        this.parameters = constructor.getParameterTypes();
        ClassUtil.forceAccess(constructor);
    }
    
    @Override
    public String getName() {
        return this.constructor.getName();
    }
    
    public Constructor getConstructor() {
        return this.constructor;
    }
    
    public Class[] getParameters() {
        return this.parameters;
    }
    
    public boolean isDefault() {
        return this.parameters.length == 0;
    }
}
