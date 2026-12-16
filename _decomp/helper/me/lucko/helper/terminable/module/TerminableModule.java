// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.terminable.module;

import javax.annotation.Nonnull;
import me.lucko.helper.terminable.TerminableConsumer;

public interface TerminableModule
{
    void setup(@Nonnull final TerminableConsumer p0);
    
    default void bindModuleWith(@Nonnull final TerminableConsumer consumer) {
        consumer.bindModule(this);
    }
}
