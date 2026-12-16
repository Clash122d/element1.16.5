// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class ThreadLocalSelectArg extends BaseArgumentHolder
{
    private ThreadLocal<ValueWrapper> threadValue;
    
    public ThreadLocalSelectArg() {
        this.threadValue = new ThreadLocal<ValueWrapper>();
    }
    
    public ThreadLocalSelectArg(final String columnName, final Object value) {
        super(columnName);
        this.threadValue = new ThreadLocal<ValueWrapper>();
        this.setValue(value);
    }
    
    public ThreadLocalSelectArg(final SqlType sqlType, final Object value) {
        super(sqlType);
        this.threadValue = new ThreadLocal<ValueWrapper>();
        this.setValue(value);
    }
    
    public ThreadLocalSelectArg(final Object value) {
        this.threadValue = new ThreadLocal<ValueWrapper>();
        this.setValue(value);
    }
    
    @Override
    protected Object getValue() {
        final ValueWrapper wrapper = this.threadValue.get();
        if (wrapper == null) {
            return null;
        }
        return wrapper.value;
    }
    
    @Override
    public void setValue(final Object value) {
        this.threadValue.set(new ValueWrapper(value));
    }
    
    @Override
    protected boolean isValueSet() {
        return this.threadValue.get() != null;
    }
    
    private static class ValueWrapper
    {
        Object value;
        
        public ValueWrapper(final Object value) {
            this.value = value;
        }
    }
}
