// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.classic;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.CallbackException;
import ru.elementcraft.commons.__libraries__.org.hibernate.Session;

public interface Lifecycle
{
    public static final boolean VETO = true;
    public static final boolean NO_VETO = false;
    
    default boolean onSave(final Session s) throws CallbackException {
        return false;
    }
    
    default boolean onUpdate(final Session s) throws CallbackException {
        return false;
    }
    
    default boolean onDelete(final Session s) throws CallbackException {
        return false;
    }
    
    default void onLoad(final Session s, final Object id) {
        if (id == null || id instanceof Serializable) {
            this.onLoad(s, (Serializable)id);
        }
    }
    
    @Deprecated(since = "6.0")
    default void onLoad(final Session s, final Serializable id) {
    }
}
