// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector;

import java.lang.reflect.Method;

public interface Injector<CONTEXT>
{
     <T> T createInstance(final Class<T> p0, final InvokeContext<CONTEXT> p1);
    
     <T> T createInstance(final Class<T> p0);
    
    Object invokeMethod(final Method p0, final Object p1, final InvokeContext<CONTEXT> p2);
    
    Object invokeMethod(final Method p0, final Object p1);
    
    InjectorSettings<CONTEXT> settings();
}
