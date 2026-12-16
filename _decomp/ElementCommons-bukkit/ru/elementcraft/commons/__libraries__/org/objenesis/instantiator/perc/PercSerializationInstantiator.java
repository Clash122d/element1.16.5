// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.perc;

import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.SERIALIZATION)
public class PercSerializationInstantiator<T> implements ObjectInstantiator<T>
{
    private final Object[] typeArgs;
    private final Method newInstanceMethod;
    
    public PercSerializationInstantiator(final Class<T> type) {
        Class<? super T> unserializableType;
        for (unserializableType = type; Serializable.class.isAssignableFrom(unserializableType); unserializableType = unserializableType.getSuperclass()) {}
        try {
            final Class<?> percMethodClass = Class.forName("COM.newmonics.PercClassLoader.Method");
            (this.newInstanceMethod = ObjectInputStream.class.getDeclaredMethod("noArgConstruct", Class.class, Object.class, percMethodClass)).setAccessible(true);
            final Class<?> percClassClass = Class.forName("COM.newmonics.PercClassLoader.PercClass");
            final Method getPercClassMethod = percClassClass.getDeclaredMethod("getPercClass", Class.class);
            final Object someObject = getPercClassMethod.invoke(null, unserializableType);
            final Method findMethodMethod = someObject.getClass().getDeclaredMethod("findMethod", String.class);
            final Object percMethod = findMethodMethod.invoke(someObject, "<init>()V");
            this.typeArgs = new Object[] { unserializableType, type, percMethod };
        }
        catch (final ClassNotFoundException | NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            throw new ObjenesisException(e);
        }
    }
    
    @Override
    public T newInstance() {
        try {
            return (T)this.newInstanceMethod.invoke(null, this.typeArgs);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            throw new ObjenesisException(e);
        }
    }
}
