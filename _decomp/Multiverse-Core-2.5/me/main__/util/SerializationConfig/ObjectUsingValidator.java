// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

public abstract class ObjectUsingValidator<T, U> implements Validator<T>
{
    @Deprecated
    @Override
    public final T validateChange(final String property, final T newValue, final T oldValue) throws ChangeDeniedException, UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }
    
    public abstract T validateChange(final String p0, final T p1, final T p2, final U p3) throws ChangeDeniedException;
}
