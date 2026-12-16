// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.basic;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.NOT_COMPLIANT)
public class FailingInstantiator<T> implements ObjectInstantiator<T>
{
    public FailingInstantiator(final Class<T> type) {
    }
    
    @Override
    public T newInstance() {
        throw new ObjenesisException("Always failing");
    }
}
