// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.gcj;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;

@Instantiator(Typology.STANDARD)
public class GCJInstantiator<T> extends GCJInstantiatorBase<T>
{
    public GCJInstantiator(final Class<T> type) {
        super(type);
    }
    
    @Override
    public T newInstance() {
        try {
            return this.type.cast(GCJInstantiator.newObjectMethod.invoke(GCJInstantiator.dummyStream, this.type, Object.class));
        }
        catch (final RuntimeException | IllegalAccessException | InvocationTargetException e) {
            throw new ObjenesisException(e);
        }
    }
}
