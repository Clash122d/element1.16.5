// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.transform;

import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TypedTupleTransformer;

@Deprecated
public class AliasToBeanConstructorResultTransformer<T> implements ResultTransformer<T>, TypedTupleTransformer<T>
{
    private final Constructor<T> constructor;
    
    public AliasToBeanConstructorResultTransformer(final Constructor<T> constructor) {
        this.constructor = constructor;
    }
    
    @Override
    public Class<T> getTransformedType() {
        return this.constructor.getDeclaringClass();
    }
    
    @Override
    public T transformTuple(final Object[] tuple, final String[] aliases) {
        try {
            return this.constructor.newInstance(tuple);
        }
        catch (final Exception e) {
            throw new InstantiationException("Could not instantiate class", this.constructor.getDeclaringClass(), e);
        }
    }
    
    @Override
    public int hashCode() {
        return this.constructor.hashCode();
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof AliasToBeanConstructorResultTransformer && this.constructor.equals(((AliasToBeanConstructorResultTransformer)other).constructor);
    }
}
