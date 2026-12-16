// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis;

import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

public interface Objenesis
{
     <T> T newInstance(final Class<T> p0);
    
     <T> ObjectInstantiator<T> getInstantiatorOf(final Class<T> p0);
}
