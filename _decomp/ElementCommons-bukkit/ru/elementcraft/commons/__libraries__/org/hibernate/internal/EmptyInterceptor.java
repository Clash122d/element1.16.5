// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.Interceptor;

public final class EmptyInterceptor implements Interceptor, Serializable
{
    public static final Interceptor INSTANCE;
    
    private EmptyInterceptor() {
    }
    
    @Override
    public boolean onLoad(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) {
        return false;
    }
    
    @Override
    public boolean onFlushDirty(final Object entity, final Object id, final Object[] currentState, final Object[] previousState, final String[] propertyNames, final Type[] types) {
        return false;
    }
    
    @Override
    public boolean onSave(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) {
        return false;
    }
    
    @Override
    public void onDelete(final Object entity, final Object id, final Object[] state, final String[] propertyNames, final Type[] types) {
    }
    
    @Override
    public int[] findDirty(final Object entity, final Object id, final Object[] currentState, final Object[] previousState, final String[] propertyNames, final Type[] types) {
        return null;
    }
    
    @Override
    public Object getEntity(final String entityName, final Object id) {
        return null;
    }
    
    static {
        INSTANCE = new EmptyInterceptor();
    }
}
