// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.lang.invoke.MethodHandle;

public final class InvokeByName
{
    private final String name;
    private final MethodHandle getter;
    private final MethodHandle invoker;
    
    public InvokeByName(final String name, final Class<?> targetClass) {
        this(name, targetClass, Object.class, (Class<?>[])new Class[0]);
    }
    
    public InvokeByName(final String name, final Class<?> targetClass, final Class<?> rtype, final Class<?>... ptypes) {
        this.name = name;
        this.getter = Bootstrap.createDynamicInvoker(name, 2, Object.class, targetClass);
        final int plength = ptypes.length;
        Class<?>[] finalPtypes;
        if (plength == 0) {
            finalPtypes = new Class[] { Object.class, targetClass };
        }
        else {
            finalPtypes = new Class[plength + 2];
            finalPtypes[0] = Object.class;
            finalPtypes[1] = targetClass;
            System.arraycopy(ptypes, 0, finalPtypes, 2, plength);
        }
        this.invoker = Bootstrap.createDynamicCallInvoker(rtype, finalPtypes);
    }
    
    public String getName() {
        return this.name;
    }
    
    public MethodHandle getGetter() {
        return this.getter;
    }
    
    public MethodHandle getInvoker() {
        return this.invoker;
    }
}
