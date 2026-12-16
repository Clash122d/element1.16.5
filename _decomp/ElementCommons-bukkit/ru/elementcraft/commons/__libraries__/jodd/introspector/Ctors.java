// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.lang.reflect.Constructor;

public class Ctors
{
    protected final ClassDescriptor classDescriptor;
    protected final CtorDescriptor[] allCtors;
    protected CtorDescriptor defaultCtor;
    
    public Ctors(final ClassDescriptor classDescriptor) {
        this.classDescriptor = classDescriptor;
        this.allCtors = this.inspectConstructors();
    }
    
    protected CtorDescriptor[] inspectConstructors() {
        final Class type = this.classDescriptor.getType();
        final Constructor[] ctors = type.getDeclaredConstructors();
        final CtorDescriptor[] allCtors = new CtorDescriptor[ctors.length];
        for (int i = 0; i < ctors.length; ++i) {
            final Constructor ctor = ctors[i];
            final CtorDescriptor ctorDescriptor = this.createCtorDescriptor(ctor);
            allCtors[i] = ctorDescriptor;
            if (ctorDescriptor.isDefault()) {
                this.defaultCtor = ctorDescriptor;
            }
        }
        return allCtors;
    }
    
    protected CtorDescriptor createCtorDescriptor(final Constructor ctor) {
        return new CtorDescriptor(this.classDescriptor, ctor);
    }
    
    public CtorDescriptor getDefaultCtor() {
        return this.defaultCtor;
    }
    
    public CtorDescriptor getCtorDescriptor(final Class... args) {
        for (final CtorDescriptor ctorDescriptor : this.allCtors) {
            final Class[] arg = ctorDescriptor.getParameters();
            Label_0076: {
                if (arg.length == args.length) {
                    for (int j = 0; j < arg.length; ++j) {
                        if (arg[j] != args[j]) {
                            break Label_0076;
                        }
                    }
                    return ctorDescriptor;
                }
            }
        }
        return null;
    }
    
    CtorDescriptor[] getAllCtorDescriptors() {
        return this.allCtors;
    }
}
