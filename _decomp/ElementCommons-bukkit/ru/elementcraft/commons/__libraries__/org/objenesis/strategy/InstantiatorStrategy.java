// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.strategy;

import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

public interface InstantiatorStrategy
{
     <T> ObjectInstantiator<T> newInstantiatorOf(final Class<T> p0);
}
