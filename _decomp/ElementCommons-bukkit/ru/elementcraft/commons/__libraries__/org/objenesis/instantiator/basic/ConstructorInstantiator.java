// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.basic;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.NOT_COMPLIANT)
public class ConstructorInstantiator<T> implements ObjectInstantiator<T>
{
    protected Constructor<T> constructor;
    
    public ConstructorInstantiator(final Class<T> type) {
        try {
            this.constructor = type.getDeclaredConstructor((Class<?>[])null);
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
    
    @Override
    public T newInstance() {
        try {
            return this.constructor.newInstance((Object[])null);
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
