// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.android;

import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Typology;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.annotations.Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

@Instantiator(Typology.STANDARD)
public class Android10Instantiator<T> implements ObjectInstantiator<T>
{
    private final Class<T> type;
    private final Method newStaticMethod;
    
    public Android10Instantiator(final Class<T> type) {
        this.type = type;
        this.newStaticMethod = getNewStaticMethod();
    }
    
    @Override
    public T newInstance() {
        try {
            return this.type.cast(this.newStaticMethod.invoke(null, this.type, Object.class));
        }
        catch (final Exception e) {
            throw new ObjenesisException(e);
        }
    }
    
    private static Method getNewStaticMethod() {
        try {
            final Method newStaticMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
            newStaticMethod.setAccessible(true);
            return newStaticMethod;
        }
        catch (final RuntimeException | NoSuchMethodException e) {
            throw new ObjenesisException(e);
        }
    }
}
