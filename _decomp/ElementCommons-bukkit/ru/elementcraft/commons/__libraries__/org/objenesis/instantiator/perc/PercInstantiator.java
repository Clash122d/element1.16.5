// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.perc;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.STANDARD)
public class PercInstantiator<T> implements ObjectInstantiator<T>
{
    private final Method newInstanceMethod;
    private final Object[] typeArgs;
    
    public PercInstantiator(final Class<T> type) {
        (this.typeArgs = new Object[] { null, Boolean.FALSE })[0] = type;
        try {
            (this.newInstanceMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Boolean.TYPE)).setAccessible(true);
        }
        catch (final RuntimeException | NoSuchMethodException e) {
            throw new ObjenesisException(e);
        }
    }
    
    @Override
    public T newInstance() {
        try {
            return (T)this.newInstanceMethod.invoke(null, this.typeArgs);
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
