// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.sun;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.io.NotSerializableException;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.SerializationInstantiatorHelper;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.SERIALIZATION)
public class SunReflectionFactorySerializationInstantiator<T> implements ObjectInstantiator<T>
{
    private final Constructor<T> mungedConstructor;
    
    public SunReflectionFactorySerializationInstantiator(final Class<T> type) {
        final Class<? super T> nonSerializableAncestor = SerializationInstantiatorHelper.getNonSerializableSuperClass(type);
        Constructor<? super T> nonSerializableAncestorConstructor;
        try {
            nonSerializableAncestorConstructor = nonSerializableAncestor.getDeclaredConstructor((Class<?>[])null);
        }
        catch (final NoSuchMethodException e) {
            throw new ObjenesisException(new NotSerializableException(type + " has no suitable superclass constructor"));
        }
        (this.mungedConstructor = SunReflectionFactoryHelper.newConstructorForSerialization(type, nonSerializableAncestorConstructor)).setAccessible(true);
    }
    
    @Override
    public T newInstance() {
        try {
            return this.mungedConstructor.newInstance((Object[])null);
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
