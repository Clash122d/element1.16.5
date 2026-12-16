// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;

public class NativeQueryConstructorTransformer<T> implements TupleTransformer<T>
{
    private final Class<T> resultClass;
    private Constructor<T> constructor;
    
    private Constructor<T> constructor(final Object[] elements) {
        if (this.constructor == null) {
            try {
                for (final Constructor<?> candidate : this.resultClass.getDeclaredConstructors()) {
                    final Class<?>[] parameterTypes = candidate.getParameterTypes();
                    if (parameterTypes.length == elements.length) {
                        if (this.constructor != null) {
                            this.constructor = null;
                            break;
                        }
                        (this.constructor = this.resultClass.getDeclaredConstructor(parameterTypes)).setAccessible(true);
                    }
                }
            }
            catch (final Exception e) {
                throw new InstantiationException("Cannot instantiate query result type", this.resultClass, e);
            }
            if (this.constructor == null) {
                throw new InstantiationException("Result class must have a single constructor with exactly " + elements.length + " parameters", (Class<?>)this.resultClass);
            }
        }
        return this.constructor;
    }
    
    public NativeQueryConstructorTransformer(final Class<T> resultClass) {
        this.resultClass = resultClass;
    }
    
    @Override
    public T transformTuple(final Object[] tuple, final String[] aliases) {
        try {
            return this.constructor(tuple).newInstance(tuple);
        }
        catch (final Exception e) {
            throw new InstantiationException("Cannot instantiate query result type", this.resultClass, e);
        }
    }
}
