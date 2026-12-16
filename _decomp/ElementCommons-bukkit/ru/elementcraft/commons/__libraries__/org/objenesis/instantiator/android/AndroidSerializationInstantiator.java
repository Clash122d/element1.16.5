// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.android;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.lang.reflect.Method;
import java.io.ObjectStreamClass;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.SERIALIZATION)
public class AndroidSerializationInstantiator<T> implements ObjectInstantiator<T>
{
    private final Class<T> type;
    private final ObjectStreamClass objectStreamClass;
    private final Method newInstanceMethod;
    
    public AndroidSerializationInstantiator(final Class<T> type) {
        this.type = type;
        this.newInstanceMethod = getNewInstanceMethod();
        Method m;
        try {
            m = ObjectStreamClass.class.getMethod("lookupAny", Class.class);
        }
        catch (final NoSuchMethodException e) {
            throw new ObjenesisException(e);
        }
        try {
            this.objectStreamClass = (ObjectStreamClass)m.invoke(null, type);
        }
        catch (final IllegalAccessException | InvocationTargetException e2) {
            throw new ObjenesisException(e2);
        }
    }
    
    @Override
    public T newInstance() {
        try {
            return this.type.cast(this.newInstanceMethod.invoke(this.objectStreamClass, this.type));
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw new ObjenesisException(e);
        }
    }
    
    private static Method getNewInstanceMethod() {
        try {
            final Method newInstanceMethod = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class);
            newInstanceMethod.setAccessible(true);
            return newInstanceMethod;
        }
        catch (final RuntimeException | NoSuchMethodException e) {
            throw new ObjenesisException(e);
        }
    }
}
