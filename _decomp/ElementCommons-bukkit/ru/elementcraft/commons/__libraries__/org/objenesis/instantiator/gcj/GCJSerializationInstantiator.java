// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.gcj;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.SerializationInstantiatorHelper;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;

@Instantiator(Typology.SERIALIZATION)
public class GCJSerializationInstantiator<T> extends GCJInstantiatorBase<T>
{
    private final Class<? super T> superType;
    
    public GCJSerializationInstantiator(final Class<T> type) {
        super(type);
        this.superType = SerializationInstantiatorHelper.getNonSerializableSuperClass(type);
    }
    
    @Override
    public T newInstance() {
        try {
            return this.type.cast(GCJSerializationInstantiator.newObjectMethod.invoke(GCJSerializationInstantiator.dummyStream, this.type, this.superType));
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
