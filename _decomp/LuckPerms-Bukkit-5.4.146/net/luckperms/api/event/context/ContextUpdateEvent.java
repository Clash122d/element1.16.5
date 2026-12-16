// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.context;

import java.util.Optional;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.event.LuckPermsEvent;

public interface ContextUpdateEvent extends LuckPermsEvent
{
    @Param(0)
    Object getSubject();
    
    default <T> Optional<T> getSubject(final Class<T> subjectClass) {
        final Object subject = this.getSubject();
        return subjectClass.isInstance(subject) ? Optional.of(subjectClass.cast(subject)) : Optional.empty();
    }
}
