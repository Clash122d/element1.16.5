// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.sun;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.util.UnsafeUtils;
import sun.misc.Unsafe;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.STANDARD)
public class UnsafeFactoryInstantiator<T> implements ObjectInstantiator<T>
{
    private final Unsafe unsafe;
    private final Class<T> type;
    
    public UnsafeFactoryInstantiator(final Class<T> type) {
        this.unsafe = UnsafeUtils.getUnsafe();
        this.type = type;
    }
    
    @Override
    public T newInstance() {
        try {
            return this.type.cast(this.unsafe.allocateInstance(this.type));
        }
        catch (final InstantiationException e) {
            throw new ObjenesisException(e);
        }
    }
}
