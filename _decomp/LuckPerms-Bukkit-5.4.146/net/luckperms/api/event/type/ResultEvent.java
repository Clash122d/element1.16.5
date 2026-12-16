// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.type;

import net.luckperms.api.event.util.Param;
import java.util.concurrent.atomic.AtomicReference;

public interface ResultEvent<T>
{
    @Param(-1)
    AtomicReference<T> result();
    
    default boolean hasResult() {
        return this.result().get() != null;
    }
}
