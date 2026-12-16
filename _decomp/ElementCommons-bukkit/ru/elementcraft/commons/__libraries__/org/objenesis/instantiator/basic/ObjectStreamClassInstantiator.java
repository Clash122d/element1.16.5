// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.basic;

import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.io.ObjectStreamClass;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.SERIALIZATION)
public class ObjectStreamClassInstantiator<T> implements ObjectInstantiator<T>
{
    private static Method newInstanceMethod;
    private final ObjectStreamClass objStreamClass;
    
    private static void initialize() {
        if (ObjectStreamClassInstantiator.newInstanceMethod == null) {
            try {
                (ObjectStreamClassInstantiator.newInstanceMethod = ObjectStreamClass.class.getDeclaredMethod("newInstance", (Class<?>[])new Class[0])).setAccessible(true);
            }
            catch (final RuntimeException | NoSuchMethodException e) {
                throw new ObjenesisException(e);
            }
        }
    }
    
    public ObjectStreamClassInstantiator(final Class<T> type) {
        initialize();
        this.objStreamClass = ObjectStreamClass.lookup(type);
    }
    
    @Override
    public T newInstance() {
        try {
            return (T)ObjectStreamClassInstantiator.newInstanceMethod.invoke(this.objStreamClass, new Object[0]);
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
}
