// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Constructor;

public interface Invoker
{
    Object newInstance(final Constructor<?> p0, final Object[] p1) throws InstantiationException, IllegalAccessException, InvocationTargetException;
    
    @MaybeNull
    Object invoke(final Method p0, @MaybeNull final Object p1, @MaybeNull final Object[] p2) throws IllegalAccessException, InvocationTargetException;
}
