// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.android;

import java.lang.reflect.InvocationTargetException;
import java.io.ObjectStreamClass;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.STANDARD)
public class Android17Instantiator<T> implements ObjectInstantiator<T>
{
    private final Class<T> type;
    private final Method newInstanceMethod;
    private final Integer objectConstructorId;
    
    public Android17Instantiator(final Class<T> type) {
        this.type = type;
        this.newInstanceMethod = getNewInstanceMethod();
        this.objectConstructorId = findConstructorIdForJavaLangObjectConstructor();
    }
    
    @Override
    public T newInstance() {
        try {
            return this.type.cast(this.newInstanceMethod.invoke(null, this.type, this.objectConstructorId));
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
    
    private static Method getNewInstanceMethod() {
        try {
            final Method newInstanceMethod = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            newInstanceMethod.setAccessible(true);
            return newInstanceMethod;
        }
        catch (final RuntimeException | NoSuchMethodException e) {
            throw new ObjenesisException(e);
        }
    }
    
    private static Integer findConstructorIdForJavaLangObjectConstructor() {
        try {
            final Method newInstanceMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            newInstanceMethod.setAccessible(true);
            return (Integer)newInstanceMethod.invoke(null, Object.class);
        }
        catch (final RuntimeException | NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
            throw new ObjenesisException(e);
        }
    }
}
