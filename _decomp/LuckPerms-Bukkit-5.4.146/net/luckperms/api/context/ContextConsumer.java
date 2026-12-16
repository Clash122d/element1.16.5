// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import java.util.Iterator;

@FunctionalInterface
public interface ContextConsumer
{
    void accept(final String p0, final String p1);
    
    default void accept(final Context context) {
        this.accept(context.getKey(), context.getValue());
    }
    
    default void accept(final ContextSet contextSet) {
        for (final Context entry : contextSet) {
            this.accept(entry);
        }
    }
}
